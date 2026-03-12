public class Motorcycle extends Vehicle {
    int cc;
    public Motorcycle( String type, String fuelType  , int cc ) {
        super(type,  fuelType);
        this.cc = cc;
    }
    @Override
    public void displayInfo(){
        System.out.println(type);
        System.out.println(fuelType);
        System.out.println(cc);
    }
}
