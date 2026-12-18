# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project

Weindings is an Android app for wine discovery, built with Kotlin and Jetpack Compose. It is structured as a single Gradle module (`app`) and follows MVVM with Hilt dependency injection.

## Common Commands

Build the debug APK:

```bash
./gradlew :app:assembleDebug
```

Run unit tests:

```bash
./gradlew :app:testDebugUnitTest
```

Run a single unit test class:

```bash
./gradlew :app:testDebugUnitTest --tests "com.example.weindings.ExampleUnitTest"
```

Run lint:

```bash
./gradlew :app:lintDebug
```

Clean build:

```bash
./gradlew clean :app:assembleDebug
```

Install debug APK on a connected device or emulator:

```bash
./gradlew :app:installDebug
```

The Android SDK path is configured in `local.properties`. If it is missing, create it with:

```properties
sdk.dir=/path/to/android-sdk
```

## Architecture

### Dependency Injection

Hilt is used for DI. The application entry point is `WeindingsApplication` (`@HiltAndroidApp`). `MainActivity` is annotated with `@AndroidEntryPoint`. ViewModels use `@HiltViewModel` and are injected via `hiltViewModel()` in Compose screens.

Network and data dependencies are provided in `di/AppModule`. It configures OkHttp (with auth interceptor and logging), Moshi, Retrofit, and exposes `AuthApi` and `WineApi`.

### Data Layer

- `data/remote/` — Retrofit API interfaces (`AuthApi`, `WineApi`) and DTOs.
- `data/local/` — `TokenManager` stores the auth token in `EncryptedSharedPreferences`.
- `data/repository/` — Repositories expose suspend functions returning sealed result types (`AuthResult`, `WineResult`).

`AuthRepository` handles registration and stores the returned token. `WineRepository` loads the wine list and maps DTOs to domain models. In debug builds, `WineRepository` falls back to mock wines when the API call fails (`BuildConfig.DEBUG`).

### Domain Layer

- `domain/model/` — Plain Kotlin domain models, e.g. `Wine`.

### UI Layer

- `ui/screens/` — Top-level screens (`DiscoverScreen`, `FavoritesScreen`, `ProfileScreen`) and auth screens under `ui/screens/auth/`.
- `ui/components/` — Reusable Composables, e.g. `WineCard`.
- `ui/viewmodel/` — Hilt ViewModels exposing `StateFlow` based UI states.
- `ui/navigation/` — `AuthNavGraph` for the auth flow and `MainApp` for the bottom-navigation main flow.

`WeindingsApp` decides between auth and main flow based on `TokenManager.isLoggedIn()`.

### Navigation

- Auth flow: `Register` → `Login` (handled by `AuthNavGraph`).
- Main flow: `Discover` / `Favorites` / `Profile` in a bottom navigation bar (`MainApp`).

### Networking

The base URL is currently a placeholder:

```kotlin
private const val BASE_URL = "https://api.weindings.example.com/v1/"
```

Change it in `di/AppModule` when a real backend is available. `AuthInterceptor` attaches the stored bearer token to authenticated requests.

## Development Notes

- `minSdk` is 26, `compileSdk` and `targetSdk` are 34.
- `BuildConfig` is enabled (`buildConfig = true`) to support debug-only behavior.
- Compose previews and `@Preview` Composables should be added for new screens where practical.
- String resources belong in `res/values/strings.xml`; colors are defined in `ui/theme/Color.kt` and the Material theme.

## Workflow

Follow the conventions in `CONTRIBUTING.md`:

- Branch from `main`: `feature/<issue-id>-short-description`
- Use Conventional Commits: `feat(scope): description`
- Reference the issue in PR descriptions: `Closes #<number>`
- Do not merge your own PR without review

## Testing Without a Backend

Because the API URL is a placeholder, auth calls fail and the wine list loads mock data in debug builds. To test the main UI immediately, install a debug APK and log in or register — the call will fail, but the app currently treats a successful registration token as valid and navigates to the main flow. For a smoother guest-only test, consider adding a "Continue as guest" option or adjusting the auth success condition during development.
