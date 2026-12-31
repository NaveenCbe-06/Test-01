# Craftora Architecture

Craftora follows a clean offline-first **MVVM + Repository** architecture using Jetpack Compose, Coroutines/Flow, Room, and Navigation Compose.

## Package Structure (`com.craftora.app`)

```text
com.craftora.app
├── CraftoraApplication.kt        # Initializes CraftoraAppContainer
├── MainActivity.kt               # Observes theme preference & hosts CraftoraNavHost
├── data/
│   ├── CraftoraAppContainer.kt   # Dependency container owning Room DB & repositories
│   ├── local/                    # Room Entities, DAOs, CraftoraDatabase (v2, MIGRATION_1_2)
│   ├── model/                    # Domain models (Home, Map, CraftDetail, Learn)
│   └── repository/               # Verified catalogs & Room/in-memory repositories
└── ui/
    ├── components/               # Brand mark, cards, buttons, icons, InteractiveIndiaMap
    ├── navigation/               # 5 primary destinations, bottom bar, NavHost
    ├── screens/
    │   ├── splash/               # Launch-only animated brand screen
    │   ├── home/                 # HomeScreen + HomeViewModel
    │   ├── map/                  # MapScreen + MapViewModel
    │   ├── detail/               # CraftDetailScreen + CraftDetailViewModel
    │   ├── learn/                # LearnScreen/ViewModel + LessonDetailScreen/ViewModel
    │   ├── saved/                # SavedScreen + SavedViewModel
    │   └── profile/              # ProfileScreen + ProfileViewModel
    └── theme/                    # Color, Type, Shape, Spacing, CraftoraTheme
```

## Room Database Schema (`craftora.db`, version 2)

| Table | Purpose |
|---|---|
| `crafts` | Seeded verified craft records for all 28 Indian states (materials, technique, image source) |
| `saved_crafts` | User-bookmarked craft IDs with timestamps |
| `lesson_progress` | Per-lesson completion state & updated timestamp |
| `quiz_results` | Historical quiz scores ranked by percentage accuracy |
| `user_preferences` | Singleton row for dark/light theme, display name, and bio |

## Screen → ViewModel → Repository Flow

Every screen collects immutable `StateFlow` UI state via `collectAsStateWithLifecycle()` and dispatches user actions back to its ViewModel, keeping business logic, persistence, and rendering cleanly separated.
