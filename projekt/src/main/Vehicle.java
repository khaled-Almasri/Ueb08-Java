public class Vehicle {
    public String type;
    public String fuelType;

    public Vehicle(String type, String fuelType) {
        this.type = type;
        this.fuelType = fuelType;
    }

    public void displayInfo() {
        System.out.println(type);
        System.out.println(fuelType);
    }

    public boolean compare(Vehicle other) {
     return this.getClass()== other.getClass();

    }
}

