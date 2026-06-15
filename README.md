# Streamly

A Kotlin Multiplatform anime streaming app for Android and iOS, built with a Netflix/Crunchyroll-inspired design.  
Data is powered by the [Jikan API](https://api.jikan.moe/v4/) (MyAnimeList unofficial).

---

## Screenshots

<p align="center">
  <img src="docs/screenshots/home_screen.png" width="270" alt="Home Screen"/>
  &nbsp;&nbsp;&nbsp;
  <img src="docs/screenshots/detail_screen.png" width="270" alt="Detail Screen"/>
</p>

<p align="center">
  <em>Home — Featured banner, Trending & Seasonal carousels</em>
  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
  <em>Detail — Score, rank, episodes, synopsis & genre tags</em>
</p>

---

## Tech Stack

| Category | Library / Tool |
|---|---|
| Language | Kotlin 2.4.0 |
| UI | Compose Multiplatform 1.11.1 |
| DI | Koin 4.0.0 |
| Networking | Ktor 3.1.3 |
| Images | Coil 3.1.0 (coil-network-ktor3) |
| Navigation | navigation-compose 2.9.0-alpha01 (type-safe) |
| Serialization | kotlinx-serialization 1.8.1 |
| API | Jikan v4 (MyAnimeList) |

---

## Architecture

Clean Architecture + MVVM + Feature First

```
presentation → domain ← data
```

Each feature (home, browse, detail, my list, profile) is self-contained and follows the same structure:

```
features/
└── <feature>/
    ├── data/         # Repository impl, datasources, mappers
    ├── domain/       # Models, repository interfaces, use cases
    └── presentation/ # ViewModel, Screen, Components, UiState, UiEvent
```

---

## Project Structure

```
shared/src/commonMain/kotlin/fr/nocapp/streamly/
├── core/
│   ├── design/       # StreamlyTheme, colors, spacing, typography
│   ├── model/        # Shared domain models (Anime, AnimeDetail…)
│   ├── network/      # Ktor client, Jikan API service, DTOs
│   └── navigation/   # Screen (sealed @Serializable), AppNavigation
└── features/
    ├── home/         # Featured banner + Trending & Seasonal carousels
    ├── browse/       # Search + genre filter + grid
    ├── detail/       # Anime detail page
    ├── mylist/       # Saved animes (placeholder)
    └── profile/      # User profile (placeholder)
```

---

## Running the App

**Android:**
```bash
./gradlew :androidApp:assembleDebug
```

**iOS:**  
Open the `/iosApp` directory in Xcode and run from there.

---

## Running Tests

```bash
# Android
./gradlew :shared:testAndroidHostTest

# iOS
./gradlew :shared:iosSimulatorArm64Test
```

---

## Learn More

- [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)
- [Compose Multiplatform](https://www.jetbrains.com/lp/compose-multiplatform/)
- [Jikan API](https://docs.api.jikan.moe/)