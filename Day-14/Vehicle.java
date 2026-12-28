abstract class Vehicle{
    String brand;
    void start(){
        System.out.println("Vehicle Started");
    }
    abstract void fuelType();
}
class car extends Vehicle{
    void fuelType(){
        System.out.println("Petrol");
    }
}
class Bike extends Vehicle{
    void fuelType(){
        System.out.println("Diesel");
    }
}

class Main_04 {
    public static void main(String[] args){
        Bike b = new Bike();
        car c = new car();
        b.fuelType();
        c.fuelType();
    }
}