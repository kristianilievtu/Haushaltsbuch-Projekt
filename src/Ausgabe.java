// Diese Klasse repraesentiert eine einzelne Ausgabe im Haushaltsbuch.
public class Ausgabe {
	private String kategorie;
	private double betrag; 
	
	// Konstruktor zum Erstellen einer neuen Ausgabe
	public Ausgabe(String kategorie, double betrag) {
		this.kategorie = kategorie;
		this.betrag = betrag;
	}
	
	// Getter-Methoden fuer Zugriff auf die Daten
	public String getKategorie() {
		return kategorie;
	}
	
	public double getBetrag() {
		return betrag;
	}
}
