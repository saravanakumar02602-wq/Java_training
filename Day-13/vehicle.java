public class vehicle {
    void start(){
        System.out.println("All the vehicles will start.");
    }
}
class Car extends vehicle{
    @Override
    void start(){
        //super.start();
        System.out.println("Car starts...");
    }
}
class bus extends vehicle{
    @Override
    void start(){
        super.start();
        System.out.println("Bus starts...");
    }
}
class bike extends vehicle{
    @Override
    void start(){
        System.out.println("Bike starts...");
    }
}

class Main_09{
    public static void main(String[] args){
        bus b = new bus();
        b.start();
        Car c = new Car();
        c.start();
        bike bi = new bike();
        bi.start();
    }
    
}
