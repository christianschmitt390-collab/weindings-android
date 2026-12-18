# Weinfindings MVP Backlog

Initiales Product Backlog für die erste MVP-Version der Kotlin-App mit Jetpack Compose: Login, Home, Detailansicht, Favoriten und Offline-Unterstützung.

## Priorisierungs-Legende

| Priorität | Bedeutung |
| :-------- | :-------- |
| **Must**  | Im MVP-Release enthalten |
| **Should** | Kurz nach dem MVP folgen |
| **Could** | Später / Nice-to-have |

---

## E1: Authentifizierung & Benutzerkonto

### E1-F1: Login & Registrierung

**Priorität:** Must  
*Begründung:* Ohne Login keine personalisierten Favoriten. Blockiert E3/E4.

#### E1-F1-US1: Registrierung

> Als neuer Nutzer möchte ich mich registrieren können, damit ich meine Favoriten geräteübergreifend speichern kann.

**Akzeptanzkriterien:**

1. E-Mail und Passwort sind Pflichtfelder mit Echtzeit-Validierung.
2. Passwort muss mindestens 8 Zeichen haben.
3. Bei erfolgreicher Registrierung wird ein Token gespeichert und der Home-Screen geöffnet.
4. Fehlermeldungen sind nutzerfreundlich (z. B. „E-Mail bereits vergeben").

**Tasks:**

- UI: Login/Register-Screen mit Compose
- API-Integration: `POST /auth/register`
- Token-Speicherung mit `EncryptedSharedPreferences`
- Input-Validierung und Fehlerzustände

---

#### E1-F1-US2: Login

> Als bestehender Nutzer möchte ich mich mit E-Mail und Passwort anmelden können, damit ich schnell wieder Zugriff auf meine Daten habe.

**Akzeptanzkriterien:**

1. Login-Button ist aktiv erst bei gültiger E-Mail und Passwort.
2. Bei falschen Zugangsdaten wird eine generische Fehlermeldung angezeigt.
3. Ein gültiger Token wird lokal gespeichert und an nachfolgende Requests angehängt.
4. Bei App-Start mit gültigem Token wird direkt der Home-Screen geöffnet.

**Tasks:**

- UI: Login-Formular mit State-Hoisting
- API-Integration: `POST /auth/login`
- Auth-Interceptor für HTTP-Requests
- Splash/Start-Logik mit Token-Prüfung

---

### E1-F2: Logout

**Priorität:** Must  
*Begründung:* Ermöglicht Kontrolle über lokale Sitzung und geteilte Geräte.

#### E1-F2-US1: Abmelden

> Als Nutzer möchte ich mich abmelden können, damit meine Daten auf einem fremden Gerät nicht einsehbar bleiben.

**Akzeptanzkriterien:**

1. Logout ist im Profil-Menü erreichbar.
2. Lokaler Token und gecachte Nutzerdaten werden gelöscht.
3. Anschließend wird der Login-Screen angezeigt.

**Tasks:**

- UI: Logout-Option im Profil/Menu
- Lokales Löschen von Token und Cache
- Navigation zurück zum Login-Screen

---

## E2: Home & Entdecken

### E2-F1: Listenansicht der Weine

**Priorität:** Must  
*Begründung:* Kernbildschirm der App. Definiert das erste Nutzererlebnis.

#### E2-F1-US1: Weinliste anzeigen

> Als Nutzer möchte ich beim Öffnen der App eine Liste von Weinen sehen, damit ich schnell durch das Sortiment stöbern kann.

**Akzeptanzkriterien:**

1. Die Liste zeigt mindestens Name, Weingut, Jahrgang und Preis je Wein.
2. Bei leerem Server-Zustand wird ein Empty-State angezeigt.
3. Während des Ladens wird ein Skeleton oder Progress-Indicator angezeigt.
4. Bei Fehlern wird eine Retry-Option angeboten.

**Tasks:**

- UI: `LazyColumn` mit Wine-Card-Item
- API-Integration: `GET /wines`
- Loading-, Empty- und Error-States
- ViewModel mit `StateFlow`

---

#### E2-F1-US2: Weine durchsuchen

> Als Nutzer möchte ich die Weinliste durchsuchen können, damit ich gezielt einen bestimmten Wein finde.

**Akzeptanzkriterien:**

1. Suchfeld ist oberhalb der Liste erreichbar.
2. Die Suche filtert lokal oder serverseitig nach Name, Weingut oder Rebsorte.
3. Bei keinem Treffer wird ein passender Empty-State angezeigt.

**Tasks:**

- UI: `SearchBar` / `OutlinedTextField`
- Debounce-Logik für Suchanfragen
- Filter-Logik im Repository oder ViewModel

---

#### E2-F1-US3: Kategorie-Filter

> Als Nutzer möchte ich die Liste nach Kategorien filtern können, damit ich Weine nach Geschmacksrichtung oder Anlass entdecken kann.

**Akzeptanzkriterien:**

1. Filterchips für verfügbare Kategorien sind horizontal scrollbar.
2. Mehrfachauswahl und Rücksetzen sind möglich.
3. Die Liste aktualisiert sich sofort bei Filterwechsel.

**Tasks:**

- UI: `FilterChip`s
- Filter-State im ViewModel
- Kombination von Suche + Filter

---

### E2-F2: Navigation & Bottom-Bar

**Priorität:** Must  
*Begründung:* Strukturierter Zugriff auf Home, Favoriten und Profil.

#### E2-F2-US1: Bottom-Navigation

> Als Nutzer möchte ich über eine Bottom-Navigation zwischen den Hauptbereichen wechseln können, damit ich schnell zwischen Entdecken, Favoriten und Profil hin- und herwechseln kann.

**Akzeptanzkriterien:**

1. Bottom-Bar enthält mindestens „Entdecken", „Favoriten" und „Profil".
2. Der aktuelle Bereich ist visuell hervorgehoben.
3. Beim Tippen wird der entsprechende Screen angezeigt.

**Tasks:**

- Einrichtung Navigation Compose (`BottomNav` + `NavHost`)
- Icons und Labels für Tabs
- State-Synchronisation mit aktuellem Ziel

---

## E3: Detailansicht

### E3-F1: Wein-Details anzeigen

**Priorität:** Must  
*Begründung:* Verkauft das Kernerlebnis und entscheidet über Kaufabsicht/Favorisierung.

#### E3-F1-US1: Detail-Screen öffnen

> Als Nutzer möchte ich auf einen Wein tippen und Details sehen, damit ich mich über Geschmack, Herkunft und Preis informieren kann.

**Akzeptanzkriterien:**

1. Detail-Screen zeigt Name, Bild, Weingut, Jahrgang, Preis, Beschreibung und Rebsorte.
2. Beim Laden wird ein Skeleton oder Progress-Indicator angezeigt.
3. Fehlerzustände bieten Retry.
4. Zurück-Navigation ist vorhanden.

**Tasks:**

- UI: Detail-Screen mit `Column` (scrollable)
- API-Integration: `GET /wines/{id}`
- Bildladen mit Coil
- Loading-/Error-States

---

#### E3-F1-US2: Favorisieren aus Detail-Screen

> Als Nutzer möchte ich im Detail-Screen einen Wein als Favorit markieren, damit ich interessante Weine später schnell wiederfinde.

**Akzeptanzkriterien:**

1. Herz-Icon toggelt den Favoriten-Status visuell und synchronisiert mit dem Backend.
2. Bei fehlendem Netz wird der Zustand lokal zwischengespeichert und später synchronisiert.
3. Der aktuelle Favoriten-Status ist beim Öffnen des Screens korrekt dargestellt.

**Tasks:**

- UI: Favoriten-Button im Detail-Screen
- API-Integration: `POST /favorites`, `DELETE /favorites/{id}`
- Lokaler Favoriten-Cache (Room)
- Offline-Sync-Warteschlange

---

## E4: Favoriten

### E4-F1: Favoritenliste verwalten

**Priorität:** Must  
*Begründung:* Wichtigste personalisierte Funktion, motiviert zur Registrierung.

#### E4-F1-US1: Favoritenliste anzeigen

> Als Nutzer möchte ich meine favorisierten Weine in einer Liste sehen, damit ich meine persönliche Auswahl jederzeit im Blick habe.

**Akzeptanzkriterien:**

1. Der Favoriten-Tab zeigt alle favorisierten Weine an.
2. Leere Favoritenliste zeigt einen motivierenden Empty-State.
3. Bei Fehlern wird Retry angeboten.

**Tasks:**

- UI: Favoriten-Screen mit `LazyColumn`
- Repository: Favoriten aus lokalem Cache und API abgleichen
- Empty- und Error-States

---

#### E4-F1-US2: Favoriten entfernen

> Als Nutzer möchte ich Favoriten aus der Liste entfernen können, damit ich meine Liste aktuell halten kann.

**Akzeptanzkriterien:**

1. Swipe-to-Delete oder Menü-Option entfernt einen Favoriten.
2. Entfernen wird lokal sofort wirksam und im Hintergrund mit dem Backend synchronisiert.
3. Ein Undo-Snackbar erscheint kurzzeitig.

**Tasks:**

- UI: Swipe-to-Dismiss oder Kontextmenü
- Lokales Entfernen in Room
- API-Call zum Entfernen
- Snackbar mit Undo

---

## E5: Offline-Unterstützung

### E5-F1: Lokale Datenhaltung & Caching

**Priorität:** Must  
*Begründung:* Sorgt für Nutzbarkeit auch in schlechten Netzbedingungen.

#### E5-F1-US1: Weinliste offline verfügbar machen

> Als Nutzer möchte ich die zuletzt geladene Weinliste auch offline sehen können, damit ich im Keller oder Weinhandlung ohne Empfang stöbern kann.

**Akzeptanzkriterien:**

1. Weinliste wird in Room gespeichert, wenn Daten erfolgreich vom Server geladen wurden.
2. Bei fehlendem Netz wird die gecachte Liste angezeigt.
3. Ein kleiner Indikator zeigt an, wenn offline Daten angezeigt werden.

**Tasks:**

- Room-Entities und DAOs für Weine
- Repository: NetworkBoundResource-Pattern
- Offline-Indikator im UI
- Datenbank-Migration für zukünftige Schema-Änderungen

---

#### E5-F1-US2: Favoriten offline bearbeiten

> Als Nutzer möchte ich Favoriten-Änderungen offline vornehmen können, damit ich nicht warten muss, bis ich wieder online bin.

**Akzeptanzkriterien:**

1. Hinzufügen/Entfernen von Favoriten funktioniert offline und wird lokal gespeichert.
2. Bei Wiederherstellung der Verbindung werden ausstehende Änderungen automatisch synchronisiert.
3. Konflikte werden zugunsten des Server-Zustands gelöst, der Nutzer wird informiert.

**Tasks:**

- Pending-Favorites-Tabelle in Room
- WorkManager für Hintergrund-Sync
- Konfliktlösung und Nutzerbenachrichtigung

---

### E5-F2: Netzwerküberwachung

**Priorität:** Should  
*Begründung:* Verbessert die Transparenz und hilft dem Nutzer, das Offline-Verhalten zu verstehen.

#### E5-F2-US1: Online-/Offline-Status anzeigen

> Als Nutzer möchte ich sehen, ob ich gerade offline bin, damit ich weiß, warum bestimmte Daten möglicherweise nicht aktuell sind.

**Akzeptanzkriterien:**

1. Ein dezenter Banner oder Indikator zeigt den Online/Offline-Status an.
2. Der Status aktualisiert sich automatisch bei Netzwerkwechsel.
3. Der Indikator verschwindet, sobald die Verbindung wiederhergestellt ist.

**Tasks:**

- `ConnectivityManager` überwachen
- `StateFlow` für Netzwerkstatus
- UI: Banner oder Snackbar

---

## Reihenfolge & nächste Schritte

1. **E1 Authentifizierung** – Login und Registrierung als Grundlage für personalisierte Daten.
2. **E2 Home & Entdecken** – Listenansicht, Suche und Navigation.
3. **E3 Detailansicht** – Detail-Screen inklusive erster Favoriten-Aktion.
4. **E4 Favoriten** – Verwaltung der persönlichen Liste.
5. **E5 Offline-Unterstützung** – Caching und Sync als Qualitätsmerkmal.

**Empfohlener Sprint-Fokus:** Beginne mit **E1-F1** (Login/Registrierung), da dies den Zugang zu allen personalisierten Features kontrolliert. Parallel kann das UI-Grundgerüst für Home und Navigation (**E2-F2**) entstehen.
