# Weindings

Android-App zur Wein-Entdeckung, gebaut mit **Kotlin** und **Jetpack Compose**.

## MVP-Ziele

- Login & Registrierung
- Home / Entdecken mit Weinliste, Suche und Filter
- Detailansicht eines Weins
- Favoriten verwalten
- Offline-Unterstützung durch lokales Caching

## Projektstruktur

- `app/` – Android-App-Modul
- `BACKLOG.md` – Product Backlog mit Epics, Features, User Stories und Tasks

## Erste Schritte

1. Projekt in **Android Studio** öffnen (empfohlen: Hedgehog oder neuer).
2. Android Studio lädt das Gradle-Wrapper-JAR automatisch herunter.
3. `local.properties` mit `sdk.dir=<dein-android-sdk>` anlegen, falls nicht vorhanden.
4. App auf einem Emulator oder Gerät starten.

## Tech-Stack

- Jetpack Compose
- Navigation Compose
- ViewModel + StateFlow
- Retrofit + OkHttp
- Coil
- Room
- WorkManager
- EncryptedSharedPreferences
