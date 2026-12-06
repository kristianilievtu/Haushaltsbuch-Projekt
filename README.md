# Haushaltsbuch-Projekt

Eine einfache Java-Konsolenanwendung zur Verwaltung persönlicher monatlicher Ausgaben. Das Projekt wurde im Rahmen der Lehrveranstaltung Informatik (1. Studienjahr) entwickelt.

## Funktionen

* **Monatliches Budget festlegen:** Beim Start der Anwendung gibt der Benutzer sein verfügbares Monatsbudget in EUR ein.
* **Ausgaben erfassen:** Neue Ausgaben können mit Betrag und Kategorie (`Essen`, `Transport`, `Freizeit`, `Sonstiges`) gespeichert werden.
* **Ausgabenübersicht:** Anzeige aller bisher gespeicherten Ausgaben in chronologischer Reihenfolge.
* **Auswertung nach Kategorien:** Berechnung und Anzeige der Gesamtausgaben pro Kategorie.
* **Budgetkontrolle (Saldo):** Berechnung des verbleibenden Restbudgets inklusive Warnmeldung bei Budgetüberschreitung.

## Projektstruktur

* `src/Ausgabe.java` – Modellklasse, die eine einzelne Ausgabe mit den Attributen `kategorie` und `betrag` sowie den zugehörigen Getter-Methoden repräsentiert.
* `src/Main.java` – Hauptklasse mit der Konsolensteuerung (`Scanner`), der `ArrayList<Ausgabe>` zur Datenhaltung und den Methoden zur Auswertung.

## Vor- und Nachbedingungen der Kernmethoden

### 1. `ausgabeHinzufuegen(String kategorie, double betrag)`
* **Vorbedingung:** `betrag > 0` und `kategorie` ist eine gültige Kategoriebezeichnung.
* **Nachbedingung:** Ein neues `Ausgabe`-Objekt wird der Liste `ausgaben` hinzugefügt und `gesamtAusgaben` wird um `betrag` erhöht. Bei ungültigem Betrag (`<= 0`) wird eine Fehlermeldung ausgegeben und die Liste bleibt unverändert.

### 2. `nachKategorieAnzeigen()`
* **Vorbedingung:** Die Liste `ausgaben` ist initialisiert.
* **Nachbedingung:** Die Ausgaben werden nach den vier Kategorien summiert und auf der Konsole ausgegeben, ohne die gespeicherten Daten zu verändern.

### 3. `saldoAnzeigen()`
* **Vorbedingung:** Das Startbudget (`budget`) wurde beim Programmstart eingelesen.
* **Nachbedingung:** Das verbleibende Restbudget (`budget - gesamtAusgaben`) wird berechnet und angezeigt. Falls `restBudget < 0` ist, erscheint eine Warnmeldung.

## Programmablaufplan

![Programmablaufplan](programmablaufplan.png)

## Ausführung

1. Projekt in Eclipse (oder einer anderen Java-IDE) öffnen.
2. `Main.java` kompilieren und starten.
3. Den Anweisungen im Konsolenmenü folgen (Auswahl über die Zahlen `1` bis `5`).

## Autor

* Name: Kristian Iliev
* Matrikelnummer: 271226001
