package fr.nocapp.streamly.core.ui.component

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import com.composables.icons.lucide.House
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.Search
import com.composables.icons.lucide.Star
import com.composables.icons.lucide.User
import fr.nocapp.streamly.core.design.StreamlyCardSurface
import fr.nocapp.streamly.core.design.StreamlyGray
import fr.nocapp.streamly.core.design.StreamlyOrange
import fr.nocapp.streamly.core.navigation.Screen
import org.jetbrains.compose.resources.stringResource
import streamly.shared.generated.resources.Res
import streamly.shared.generated.resources.nav_browse
import streamly.shared.generated.resources.nav_home
import streamly.shared.generated.resources.nav_my_list
import streamly.shared.generated.resources.nav_profile

private data class NavItem(
    val screen: Screen,
    val icon: ImageVector,
    val label: @Composable () -> String,
)

@Composable
fun StreamlyBottomNavBar(
    currentDestination: NavDestination?,
    onNavigate: (Screen) -> Unit,
) {
    val items = listOf(
        NavItem(Screen.Home, Lucide.House, { stringResource(Res.string.nav_home) }),
        NavItem(Screen.Browse, Lucide.Search, { stringResource(Res.string.nav_browse) }),
        NavItem(Screen.MyList, Lucide.Star, { stringResource(Res.string.nav_my_list) }),
        NavItem(Screen.Profile, Lucide.User, { stringResource(Res.string.nav_profile) }),
    )

    NavigationBar(containerColor = StreamlyCardSurface) {
        items.forEach { item ->
            val selected = currentDestination?.hasRoute(item.screen::class) == true
            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(item.screen) },
                icon = { Icon(item.icon, contentDescription = null) },
                label = { Text(item.label()) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = StreamlyOrange,
                    selectedTextColor = StreamlyOrange,
                    unselectedIconColor = StreamlyGray,
                    unselectedTextColor = StreamlyGray,
                    indicatorColor = StreamlyCardSurface,
                )
            )
        }
    }
}