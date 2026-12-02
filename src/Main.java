import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // Liste fuer alle Ausgaben und Variablen fuer das Budget
    static ArrayList<Ausgabe> ausgaben = new ArrayList<>();
    static double budget = 0;
    static double gesamtAusgaben = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Startbudget einlesen
        System.out.print("Monatliches Budget (EUR): ");
        budget = scanner.nextDouble();

        boolean laeuft = true;

        // Hauptmenue-Schleife
        while (laeuft) {
            System.out.println("\n--- HAUSHALTSBUCH ---");
            System.out.println("1. Ausgabe hinzufuegen");
            System.out.println("2. Alle Ausgaben anzeigen");
            System.out.println("3. Ausgaben nach Kategorie");
            System.out.println("4. Aktuelles Saldo anzeigen");
            System.out.println("5. Beenden");
            System.out.print("Auswahl: ");

            int wahl = scanner.nextInt();

            switch (wahl) {
                case 1:
                    // Kategorie per Zahl auswaehlen
                    System.out.println("Kategorie waehlen:");
                    System.out.println("1 = Essen | 2 = Transport | 3 = Freizeit | 4 = Sonstiges");
                    System.out.print("Kategorie-Nr: ");
                    int katWahl = scanner.nextInt();

                    String kat = "Sonstiges";
                    if (katWahl == 1) {
                        kat = "Essen";
                    } else if (katWahl == 2) {
                        kat = "Transport";
                    } else if (katWahl == 3) {
                        kat = "Freizeit";
                    }

                    System.out.print("Betrag (EUR): ");
                    double betrag = scanner.nextDouble();
                    ausgabeHinzufuegen(kat, betrag);
                    break;

                case 2:
                    alleAusgabenAnzeigen();
                    break;

                case 3:
                    nachKategorieAnzeigen();
                    break;

                case 4:
                    saldoAnzeigen();
                    break;

                case 5:
                    laeuft = false;
                    System.out.println("Programm beendet.");
                    break;

                default:
                    System.out.println("Ungueltige Auswahl (1-5).");
            }
        }
        scanner.close();
    }

    // Methode 1: Prueft den Betrag und speichert die Ausgabe
    public static void ausgabeHinzufuegen(String kategorie, double betrag) {
        // Vorbedingung: Betrag muss positiv sein
        if (betrag > 0) {
            Ausgabe neueAusgabe = new Ausgabe(kategorie, betrag);
            ausgaben.add(neueAusgabe);
            gesamtAusgaben += betrag;
            System.out.println("Gespeichert!");
        } else {
            System.out.println("Fehler: Betrag muss groesser als 0 sein.");
        }
    }

    // Methode 2: Gibt alle gespeicherten Ausgaben aus
    public static void alleAusgabenAnzeigen() {
        System.out.println("\n--- Alle Ausgaben ---");
        if (ausgaben.isEmpty()) {
            System.out.println("Keine Ausgaben vorhanden.");
        } else {
            for (int i = 0; i < ausgaben.size(); i++) {
                Ausgabe a = ausgaben.get(i);
                System.out.println((i + 1) + ". " + a.getKategorie() + ": " + a.getBetrag() + " EUR");
            }
        }
    }

    // Methode 3: Summiert die Ausgaben pro Kategorie
    public static void nachKategorieAnzeigen() {
        double summeEssen = 0;
        double summeTransport = 0;
        double summeFreizeit = 0;
        double summeSonstiges = 0;

        for (int i = 0; i < ausgaben.size(); i++) {
            Ausgabe a = ausgaben.get(i);
            if (a.getKategorie().equals("Essen")) {
                summeEssen += a.getBetrag();
            } else if (a.getKategorie().equals("Transport")) {
                summeTransport += a.getBetrag();
            } else if (a.getKategorie().equals("Freizeit")) {
                summeFreizeit += a.getBetrag();
            } else {
                summeSonstiges += a.getBetrag();
            }
        }

        System.out.println("\n--- Ausgaben nach Kategorie ---");
        System.out.println("Essen: " + summeEssen + " EUR");
        System.out.println("Transport: " + summeTransport + " EUR");
        System.out.println("Freizeit: " + summeFreizeit + " EUR");
        System.out.println("Sonstiges: " + summeSonstiges + " EUR");
    }

    // Methode 4: Berechnet das verbleibende Budget
    public static void saldoAnzeigen() {
        double restBudget = budget - gesamtAusgaben;
        System.out.println("\n--- Aktuelles Saldo ---");
        System.out.println("Budget: " + budget + " EUR");
        System.out.println("Ausgaben: " + gesamtAusgaben + " EUR");
        System.out.println("Rest: " + restBudget + " EUR");

        if (restBudget < 0) {
            System.out.println("WARNUNG: Budget ueberschritten!");
        }
    }
}
