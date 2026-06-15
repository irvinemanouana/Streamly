# AI Rules — KMP Project

> Architecture: **Clean Architecture + MVVM + Feature First**
> DI: **Koin**
> UI: **Compose Multiplatform**

---

## Project Structure

```
features/
└── login/
    ├── data/
    │   ├── repository/
    │   │   └── LoginRepositoryImpl.kt
    │   ├── datasource/
    │   │   ├── remote/
    │   │   │   └── LoginRemoteDataSource.kt
    │   │   └── local/
    │   │       └── LoginLocalDataSource.kt
    │   └── mapper/
    │       └── LoginMapper.kt
    ├── domain/
    │   ├── model/
    │   │   └── User.kt
    │   ├── repository/
    │   │   └── LoginRepository.kt
    │   └── usecase/
    │       └── LoginUseCase.kt
    └── presentation/
        ├── screen/
        │   ├── LoginScreen.kt
        │   └── LoginViewModel.kt
        ├── component/
        │   ├── LoginForm.kt
        │   ├── LoginHeader.kt
        │   └── LoginFooter.kt
        ├── state/
        │   ├── LoginUiState.kt
        │   └── LoginUiEvent.kt
        └── preview/
            └── LoginPreviewData.kt
```

---

## Clean Architecture Rules

### Dependency Rule
Dependencies must always point inward: `presentation → domain ← data`

- `domain` has **no dependency** on `data` or `presentation`
- `data` implements interfaces defined in `domain`
- `presentation` depends only on `domain` (via use cases)

### Layers

| Layer | Responsibility |
|---|---|
| `domain/model` | Pure Kotlin data classes, no framework |
| `domain/repository` | Interfaces only |
| `domain/usecase` | Single-responsibility, returns `Result<T>` or `Flow<T>` |
| `data/repository` | Implements domain interfaces |
| `data/datasource` | Remote (API) and local (DB/cache) sources |
| `data/mapper` | Converts DTOs ↔ domain models |
| `presentation` | ViewModel + Composable UI |

### Use Cases
- One use case per action (`LoginUseCase`, `LogoutUseCase`, not `AuthUseCase`)
- Must be `suspend fun` or return `Flow`
- Never return raw DTOs — always map to domain models

```kotlin
class LoginUseCase(private val repository: LoginRepository) {
    suspend operator fun invoke(email: String, password: String): Result<User> =
        repository.login(email, password)
}
```

---

## MVVM Rules

### ViewModel
- Holds and exposes `UiState` as `StateFlow`
- Handles `UiEvent` from the UI
- Calls use cases only — never repositories or data sources directly
- Must not import anything from `data` layer

```kotlin
class LoginViewModel(
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEvent(event: LoginUiEvent) {
        when (event) {
            is LoginUiEvent.EmailChanged -> _uiState.update { it.copy(email = event.value) }
            is LoginUiEvent.PasswordChanged -> _uiState.update { it.copy(password = event.value) }
            LoginUiEvent.Submit -> login()
        }
    }

    private fun login() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            loginUseCase(_uiState.value.email, _uiState.value.password)
                .onSuccess { _uiState.update { it.copy(isLoading = false, isSuccess = true) } }
                .onFailure { _uiState.update { it.copy(isLoading = false, error = it.message) } }
        }
    }
}
```

### UiState / UiEvent
- `UiState` is a single immutable data class
- `UiEvent` is a sealed class

```kotlin
data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null
)

sealed class LoginUiEvent {
    data class EmailChanged(val value: String) : LoginUiEvent()
    data class PasswordChanged(val value: String) : LoginUiEvent()
    data object Submit : LoginUiEvent()
}
```

---

## Compose UI Rules

### View / Component Separation

Always separate Screens from reusable UI Components.

```
presentation/
├── screen/
│   ├── LoginScreen.kt
│   └── LoginViewModel.kt
├── component/
│   ├── LoginForm.kt
│   ├── LoginHeader.kt
│   └── LoginFooter.kt
├── state/
│   ├── LoginUiState.kt
│   └── LoginUiEvent.kt
└── preview/
    └── LoginPreviewData.kt
```

Rules:
- **Screen** files assemble the full UI and wire ViewModel → Components
- **Component** files contain reusable, stateless UI elements
- Components must **not** perform navigation
- Components must **not** access ViewModels directly
- Components receive only the data they need — no full UiState unless all fields are used
- Business logic must **never** be placed inside a Component

### Screen Structure

```kotlin
@Composable
fun LoginScreen(
    viewModel: LoginViewModel = koinViewModel(),
    onNavigateHome: () -> Unit
) { ... }

@Composable
private fun LoginContent(
    state: LoginUiState,
    onEvent: (LoginUiEvent) -> Unit
) { ... }

@Preview
@Composable
private fun LoginScreenPreview() { ... }
```

### Component Structure

```kotlin
@Composable
fun LoginForm(
    email: String,
    password: String,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit
) { ... }

@Composable
private fun InternalContent() { ... }

@Preview
@Composable
private fun LoginFormPreview() { ... }
```

### UI State — Pass Only What's Needed

```kotlin
// ✅ Good
LoginForm(
    email = state.email,
    password = state.password,
    onEmailChange = { onEvent(LoginUiEvent.EmailChanged(it)) },
    onPasswordChange = { onEvent(LoginUiEvent.PasswordChanged(it)) }
)

// ❌ Bad — exposes full state to component
LoginForm(state = entireUiState)
```

### Preview Requirement

Every public Composable must have a `@Preview`.

```kotlin
@Preview
@Composable
private fun LoginFormPreview() {
    AppTheme {
        LoginForm(
            email = "john.doe@email.com",
            password = "password",
            onEmailChange = {},
            onPasswordChange = {}
        )
    }
}
```

Rules:
- Each reusable component must have its own Preview
- Screens must have at least one Preview
- Preview data must be realistic
- Previews must not depend on network calls or dependency injection
- Use fake/hardcoded data in `preview/` package when necessary

### Design Consistency

All spacing, typography, colors, and shapes must come from the design system.

```kotlin
// ❌ Forbidden — magic values
padding(13.dp)
fontSize = 17.sp
Color.Red

// ✅ Correct — design system tokens
AppTheme.spacing.medium
AppTheme.typography.bodyMedium
AppTheme.colors.error
```

No magic values in Composables.

### Hardcoded Strings — Preview Only

It is **strictly forbidden** to use hardcoded strings directly in UI Components.

- **Composables** (Screens/Components) must receive their strings via parameters or use `stringResource()`.
- **Hardcoded strings** are only permitted in **Previews** to provide realistic test data.

```kotlin
// ❌ Forbidden — hardcoded text in component
@Composable
fun WelcomeBanner() {
    Text("Bienvenue sur Hunteal")
}

// ✅ Correct — string as parameter
@Composable
fun WelcomeBanner(title: String) {
    Text(title)
}

// ✅ Correct — Preview with hardcoded strings
@Preview
@Composable
private fun WelcomeBannerPreview() {
    AppTheme {
        WelcomeBanner(title = "Bienvenue sur Hunteal")
    }
}
```

---

## Koin — Dependency Injection

### Module Organization

Each feature defines its own Koin module, split by layer.

```kotlin
// login/data/di/LoginDataModule.kt
val loginDataModule = module {
    single<LoginRepository> { LoginRepositoryImpl(get(), get()) }
    factory { LoginRemoteDataSource(get()) }
    factory { LoginLocalDataSource(get()) }
}

// login/domain/di/LoginDomainModule.kt
val loginDomainModule = module {
    factory { LoginUseCase(get()) }
    factory { LogoutUseCase(get()) }
}

// login/presentation/di/LoginPresentationModule.kt
val loginPresentationModule = module {
    viewModel { LoginViewModel(get()) }
}
```

### Feature Module Aggregation

```kotlin
val loginModule = loginDataModule + loginDomainModule + loginPresentationModule
```

### App-Level DI

```kotlin
fun initKoin(appDeclaration: KoinAppDeclaration = {}) = startKoin {
    appDeclaration()
    modules(
        coreModule,
        networkModule,
        loginModule,
        homeModule,
        // ...
    )
}
```

### Rules
- Each feature owns its own Koin modules
- `single` for repositories and shared infrastructure (network, DB)
- `factory` for use cases (stateless, cheap to create)
- `viewModel` for ViewModels
- Never inject `data` layer classes into `presentation` — only use cases
- Platform-specific declarations (e.g. context, drivers) go in `expect/actual` modules

### In Composables

```kotlin
// Use koinViewModel() in screens
@Composable
fun LoginScreen(
    viewModel: LoginViewModel = koinViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    // ...
}
```

---

## Naming Conventions

| Type | Convention | Example |
|---|---|---|
| Screen | `<Feature>Screen` | `LoginScreen` |
| ViewModel | `<Feature>ViewModel` | `LoginViewModel` |
| UiState | `<Feature>UiState` | `LoginUiState` |
| UiEvent | `<Feature>UiEvent` | `LoginUiEvent` |
| UseCase | `<Action>UseCase` | `LoginUseCase` |
| Repository interface | `<Feature>Repository` | `LoginRepository` |
| Repository impl | `<Feature>RepositoryImpl` | `LoginRepositoryImpl` |
| Koin module | `<feature><Layer>Module` | `loginDataModule` |
| Mapper | `<Feature>Mapper` | `LoginMapper` |

---

## General Rules

- **No business logic in Composables** — logic lives in ViewModel or use cases
- **No direct repository access from ViewModel** — always go through use cases
- **No Android/platform imports in `domain`** — pure Kotlin only
- **`Result<T>` for one-shot operations**, `Flow<T>` for streams
- **Errors are part of UiState** — never throw from ViewModel to UI
- **One ViewModel per Screen** — never shared between screens
- **Feature modules are self-contained** — no cross-feature direct imports; use shared `core` or navigation contracts
