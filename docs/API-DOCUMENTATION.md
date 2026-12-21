# Casino-Mansion API-Dokumentation

Diese Dokumentation beschreibt den aktuellen Projektstand. Sie unterscheidet klar zwischen
implementierten Funktionen und dem vereinbarten API-Vertrag (Entwurf), dessen Endpunkte noch
nicht alle implementiert sind.

## Überblick

| Service | Basis-URL lokal | Zuständigkeitsbereich |
|---|---|---|
| Banking | `http://localhost:8080/casino/bank/api` | Nutzer und Geldtransaktionen |
| Slots | `http://localhost:8081/casino/slots/api` | Slot-Spiel und Spielauswertung |

Die Ports und Basis-Pfade sind in `docker-compose.yml` beziehungsweise in den jeweiligen
`application.yml`-Konfigurationen festgelegt.

## Aktueller Implementierungsstand

- Beide Spring-Boot-Anwendungen sind konfiguriert und starten einen Webserver.
- Die PostgreSQL-Datenbanken werden getrennt provisioniert.
- Noch sind keine REST-Controller implementiert.
- Der API-Vertrag beider Services ist als OpenAPI-Entwurf beschrieben (siehe unten).
- `springdoc-openapi` ist in beiden Services eingebunden.
- Swagger UI ist unter `/swagger-ui.html` erreichbar.
- Die OpenAPI-Basis wird typischerweise unter `/v3/api-docs` bereitgestellt.
- Der Banking-Service enthält das JPA-Modell `User` und Paketstrukturen für Nutzer-
  und Transaktionsfunktionen.
- Der Slots-Service enthält die geplanten Paketstrukturen für Controller, Services,
  Modelle, Repositories, Views und einen Banking-Client.

## Gemeinsame Konventionen

### Datenformat

- Request- und Response-Bodies verwenden JSON.
- Zeichen werden UTF-8-kodiert übertragen.
- Datumswerte sollen nach ISO 8601 dargestellt werden.
- Inhalte werden mit `Content-Type: application/json` gesendet und empfangen.
- Geldbeträge sind Dezimalzahlen mit höchstens 2 Nachkommastellen. Ein Einsatz ist ein
  negativer Betrag, ein Gewinn ein positiver Betrag.

### HTTP-Statuscodes

| Status | Bedeutung |
|---|---|
| `200 OK` | Operation erfolgreich ausgeführt |
| `201 Created` | Neue Ressource erstellt |
| `204 No Content` | Operation erfolgreich, ohne Response-Body |
| `400 Bad Request` | Request ungültig, Pflichtdaten fehlen oder Guthaben reicht nicht aus |
| `404 Not Found` | Angeforderte Ressource existiert nicht |
| `409 Conflict` | Operation kollidiert mit dem bestehenden Zustand |
| `422 Unprocessable Entity` | Daten sind fachlich nicht verarbeitbar |
| `500 Internal Server Error` | Unerwarteter interner Fehler |
| `503 Service Unavailable` | Der Banking-Service ist für den Slots-Service nicht erreichbar |

Im aktuellen API-Vertrag werden `200`, `201`, `400`, `404` und `503` verwendet.

### Fehlerformat

Fehler werden als RFC 7807 `application/problem+json` geliefert (in Spring Boot
`ProblemDetail`). Zusätzlich gibt es ein optionales Feld `code` für maschinenlesbare Fehler:

```json
{
  "type": "about:blank",
  "title": "Bad Request",
  "status": 400,
  "detail": "Kontostand von User 1 reicht nicht aus",
  "instance": "/casino/bank/api/transaction/user/1",
  "code": "INSUFFICIENT_FUNDS"
}
```

Dieses Format ist noch nicht in allen Controllern implementiert.

### Authentifizierung

Derzeit ist keine Authentifizierung oder Autorisierung implementiert. Die API darf daher
nicht als geschützte öffentliche Schnittstelle betrachtet werden.

## Bekanntes Datenmodell

### Banking: `User`

Das JPA-Modell `de.htwberlin.casino.banking.model.user.User` enthält folgende Felder:

| Feld | Typ | Regeln |
|---|---|---|
| `id` | Ganzzahl | Von der Datenbank generiert |
| `firstName` | String | Nicht `null`, nicht leer und maximal 50 Zeichen |
| `lastName` | String | Nicht `null`, nicht leer und maximal 50 Zeichen |

In der REST-API heißt die ID des Users `userId`:

```json
{
  "userId": 1,
  "firstName": "Max",
  "lastName": "Mustermann"
}
```

Dieser Endpunkt ist noch nicht implementiert.

## API-Vertrag

Die Endpunkte, Request-/Response-Formate und Fehlerfälle beider Services sind als
OpenAPI-Spezifikation festgelegt (Entwurf, Stand: Abstimmung im Team):

- [Banking-Service](openapi/banking-service.yml): Nutzer und Transaktionen
- [Slots-Service](openapi/slots-service.yml): Spielrunden, Spielinfos und Statistiken

Zum Ansehen kann der Inhalt einer Datei in https://editor.swagger.io eingefügt werden.

### Ablauf einer Spielrunde

1. Der Slots-Service prüft den User beim Banking-Service (`GET /user/{id}`).
2. Der Einsatz wird abgebucht (`POST /transaction/user/{id}` mit negativem Betrag).
3. Die Runde wird ausgewertet.
4. Bei Gewinn wird die Auszahlung gutgeschrieben (positiver Betrag).
5. Das Spiel wird gespeichert und als Antwort zurückgegeben.

### Fehlerfälle beim Spielen

| Fall | Status | Verhalten |
|---|---|---|
| User existiert nicht | `404` | Es wird nichts gebucht und kein Spiel gespeichert |
| Einsatz ungültig (0, negativ, mehr als 2 Nachkommastellen) | `400` | Es wird nichts gebucht |
| Guthaben reicht nicht aus | `400` mit `code: INSUFFICIENT_FUNDS` | Es wird nicht gespielt |
| Banking-Service nicht erreichbar | `503` | Es wird kein Spiel gespeichert |

## OpenAPI-Dateien

- [Banking-Service OpenAPI](openapi/banking-service.yml)
- [Slots-Service OpenAPI](openapi/slots-service.yml)

## Lokales Starten

```bash
docker compose up --build
```

Stoppen:

```bash
docker compose down
```

Mit `docker compose down -v` werden auch die Datenbankvolumes gelöscht.
