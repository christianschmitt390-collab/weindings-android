# Mitwirken an Weindings

Diese Richtlinien gelten für alle Beiträge zum Weindings-Android-Projekt.

## Branching-Modell

Wir arbeiten mit kurzlebigen Feature-Branches:

- `main` – immer deploybarer Stand
- `feature/<issue-id>-kurze-beschreibung` – neue Features
- `bugfix/<issue-id>-kurze-beschreibung` – Bugfixes
- `chore/kurze-beschreibung` – Wartung, Refactoring, Dokumentation

Beispiel:

```bash
git checkout -b feature/E1-F1-US1-login-screen
```

## Commit-Konventionen

Wir verwenden [Conventional Commits](https://www.conventionalcommits.org/):

```
<type>(<scope>): <kurze Beschreibung im Imperativ>

Optionale ausführliche Beschreibung.

Closes #<issue-nummer>
```

Typen:

- `feat` – neues Feature
- `fix` – Bugfix
- `docs` – Dokumentation
- `style` – Formatierung, keine Logik-Änderung
- `refactor` – Refactoring
- `test` – Tests
- `chore` – Wartung, Abhängigkeiten, Build

Beispiel:

```
feat(auth): add login form with email validation

Implements E1-F1-US2. Adds input validation, ViewModel state
and connects to /auth/login endpoint.

Closes #2
```

## Definition of Done

Eine User Story gilt als abgeschlossen, wenn:

1. Der Code kompiliert und die App startet.
2. Die Akzeptanzkriterien der Story erfüllt sind.
3. Der Code mindestens manuell auf einem Emulator oder Gerät getestet wurde.
4. Sinnvolle Unit-Tests für ViewModel/Repository existieren (wo sinnvoll).
5. Der Code einem Review unterzogen wurde.
6. Das zugehörige Issue auf dem Board in **Done** verschoben wurde.

## Pull Requests

1. Branch von aktuellem `main` erstellen.
2. Kleine, fokussierte Änderungen committen.
3. PR-Beschreibung verlinkt das zugehörige Issue (`Closes #<nummer>`).
4. CI-Checks müssen grün sein.
5. Mindestens ein Review-Approval einholen.

## Code Style

- Kotlin Coding Conventions beachten
- Compose: State-Hoisting bevorzugen, Preview-Composables nutzen
- Ressourcen: Strings in `strings.xml`, Farben in `Color.kt`/Themes
- Keine Hardcoded API-Keys im Code – Secrets in `local.properties`

## Fragen?

Bei Unsicherheiten erstelle ein Issue oder diskutiere im zugehörigen Ticket.
