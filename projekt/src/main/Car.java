public class Car extends Vehicle {
    private int numSeats;
    public Car(String type, String fuelType, int numSeats) {
        super(type, fuelType);
        this.numSeats = numSeats;
    }
    @Override
    public void displayInfo() {
        System.out.println(type);
        System.out.println(fuelType);
        System.out.println(numSeats);
    }
}
