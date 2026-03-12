public class Tracker {
    private int count;                  //Objektattribut
    private static int totalTrackers =0;   // Klassenattribut
    public Tracker(int startingCount) {
        this.count = startingCount;
        totalTrackers++; // Die Gesamtzahl erhöht sich jedes Mal, wenn ein neuer Tracker angelegt wird.
    }

    public int getCount() {
        return count; // Rückgabe des Counts für die aktuelle Instanz des Trackers

    }

    public static int getTotalTrackers() {
        return totalTrackers;  // Rückgabe des totalTrackers für die Tracker-Instanzen
    }

    public void increment() {  // Die Erste Methode
        this.count++;         // des counts 1 erhöhen

    }
    public void increment(int amount) {  // Die Zweite Methode akzeptiert einen Integerwert als Argument.
        this.count += amount;           //count wird um den übergebenen Wert erhöht
    }
}







