# ActionBuilder

Ein Programm, mit dem man Abläufe am PC automatisieren kann: Man setzt einen Ablauf aus Bausteinen zusammen, zum Beispiel „Maus bewegen“, „Taste drücken“ oder „Warten“, und lässt ihn automatisch abspielen.

**Selbst entwickelt · Java (Swing) · November bis Dezember 2024 · in Entwicklung**

Der ActionBuilder ist der Nachfolger meines ersten Automatisierungs-Tools „ActionManager“ aus dem Jahr 2023.

## Funktionen

- **Projekt-Übersicht:** Projekte anlegen, öffnen, umbenennen und löschen
- **Baustein-System:** `ClickKeyBlock`, `MoveMouseBlock` und `DelayBlock` erben von einer gemeinsamen Basisklasse `Block`, neue Bausteine lassen sich dadurch einfach ergänzen
- **Ausführung:** der `Executor` spielt die Bausteine eines Projekts nacheinander ab und steuert dabei Maus und Tastatur
- **Speichern** der Projekte als JSON (mit Gson)
- **Automatische Updates** über dieses Repository

## Stand

Die veröffentlichte Version 1.0 enthält das Hauptmenü und die Update-Funktion. Der Baustein-Editor ist im Quellcode schon weiter, aber noch nicht fertig.

## Aufbau des Codes

| Ordner | Inhalt |
|---|---|
| `src/logic/` | Programmstart |
| `src/ui/` | Hauptmenü, Projekt-Editor, Darstellung der Bausteine |
| `src/blocks/`, `src/block_UI/` | die einzelnen Bausteine und ihre Oberflächen |
| `src/execution/` | Abspielen eines Ablaufs |
| `src/data/` | Projekte speichern und laden, Update-Funktion |

## Starten

Voraussetzung: Java 16 oder neuer.

```
java -jar ActionBuilder-1.0.jar
```

Zum Bauen aus dem Quellcode wird [Gson 2.11.0](https://github.com/google/gson) benötigt.

Die Dateien `versions` und `ActionBuilder-*.jar` im Hauptordner werden von der Update-Funktion gelesen und bleiben deshalb dort.
