public class loesung8 {
    public static void main(String[] args) {
        Tracker track = new Tracker(5);
        track.increment(3);
        System.out.println(track.getCount());
        System.out.println(Tracker.getTotalTrackers() );

        Car toyota = new Car("Sedan",  "Benzin",  4);
        toyota.displayInfo();
        Car tesla = new Car("Sport", "Elektrizität", 2);
        tesla.displayInfo();
        Motorcycle honda = new Motorcycle("Scooter", "Benzin", 40);
        honda.displayInfo();
        Vehicle bus = new Vehicle("bus", "Diesel");

        System.out.println(bus.compare(tesla));
        System.out.println(toyota.compare(tesla));
        System.out.println(tesla.fuelType);

    }
}