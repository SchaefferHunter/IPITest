# DevTools Training

Internes Schulungsprojekt für neue Entwickler.
Java 17, Maven, JUnit 5.

## Build und Start

```bash
mvn clean install
mvn exec:java -Dexec.mainClass="com.example.training.TrainingApplication"
```

## Tests

```bash
mvn test
```

## Projektstruktur

- `src/main/java/com/example/training/` — Quellcode
- `src/test/java/com/example/training/` — Unit-Tests
- `src/main/resources/application.properties` — Konfiguration
- `docs/` — Projekt-Dokumentation
