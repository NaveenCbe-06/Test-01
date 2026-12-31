# Craftora

> Discover India's living craft heritage — an offline-first native Android application built with Kotlin, Jetpack Compose, Material 3, MVVM, Room, and Navigation Compose.

**Package:** `com.craftora.app`  
**Version:** `1.0.0` (`minSdk 24`, `targetSdk 36`, `compileSdk 37`)  
**Repository:** https://github.com/NaveenCbe-06/Test-01  

---

## Features

- **Design System:** Premium earthy dark palette (`#302019`, `#402C23`, `#493328`, `#B8532F`, `#C58B63`, `#F8EEDC`, `#D6C2AC`, `#70513F`) paired with a coordinated warm light theme and live theme switching.
- **Branded Splash Screen:** Original geometric handloom-and-vessel emblem with smooth entrance animation and transition to Home.
- **Five Bottom Navigation Destinations:** Strictly **Home**, **Map**, **Learn**, **Saved**, and **Profile** with state-preserving Navigation Compose routing.
- **Home:** Branding, notifications dialog, Namaste greeting, live search by craft/state/material, Craft of the Day, Popular Crafts, and Continue Learning.
- **Interactive India Map:** High-precision offline GeoJSON map (`3,873` vertices, zero approximate polygons) supporting tap selection, pinch-to-zoom, pan, and dynamic state cards for all **28 Indian states**.
- **Five Featured Tamil Nadu Districts/Items:**
  1. Kancheepuram — Kanchipuram Silk Sarees
  2. Thanjavur — Paintings and Dolls
  3. Madurai — Sungudi Sarees and Madurai Malli
  4. Tirunelveli — Pattamadai Mats
  5. Erode — Bhavani Jamakkalam
- **Craft Details:** One verified main photograph with attribution (no Gallery section), craft information, technique, collective artisan tradition, history, cultural significance, materials, tools, At a Glance grid, Related Crafts, and sequential How It's Made steps.
- **Learning Center:** Compact real progress tracker, 8-question interactive Knowledge Quiz with validation & scoring, collective Artisan Stories, single Topics filter row, 6 verified lessons with difficulty/reading time, and full-screen Lesson Reader with Previous/Next navigation.
- **Saved Crafts:** Room-persisted bookmarks with a clean empty state and a strictly separate **Recommended to Explore** section (`Not saved` badge).
- **Profile:** Editable learner profile, real live statistics, completed lessons list, progress-unlocked achievements (including `Sharp Scholar` at ≥80% quiz accuracy), live Dark/Light theme toggle, and About credits.
- **100% Offline-Ready:** Zero `INTERNET` permission required; all data, map boundaries, and 10 verified local WebP photographs are stored on-device.

---

## Tech Stack

- **Language:** Kotlin `2.3.20`
- **UI:** Jetpack Compose (BOM `2026.03.01`), Material 3, Material Icons Extended
- **Architecture:** MVVM + Repository pattern + `StateFlow` / Coroutines
- **Database:** Room `2.8.5` with KSP `2.3.16` (non-destructive migration `1 -> 2`)
- **Navigation:** Navigation Compose `2.9.0`
- **Testing:** JUnit 4, Kotlinx Coroutines Test, Compose UI Test, AndroidX Room Testing

---

## Build & Verify

```powershell
# Run unit tests and compile debug + androidTest
.\gradlew.bat testDebugUnitTest compileDebugKotlin compileDebugAndroidTestKotlin

# Build debug APK
.\gradlew.bat assembleDebug

# Build signed release APK (requires local gitignored keystore.properties)
.\gradlew.bat assembleRelease
```

---

## Test Summary

- **JVM Unit Tests:** `32 / 32` passed across `18` suites (`0` failures, `0` errors).
- **Android Lint:** `0` errors in `lintDebug` and `lintVitalRelease`.
- **Instrumented Tests:** Compiled cleanly (`5` suites in `app/src/androidTest/`).

---

## Credits & Attribution

See [ATTRIBUTION.md](ATTRIBUTION.md) for verified Wikimedia Commons photograph licenses and India map GeoJSON source credits.  
See [ARCHITECTURE.md](ARCHITECTURE.md) for technical architecture details.
