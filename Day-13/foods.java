abstract class Food {
    String foodName;
    //constructor
    Food(String foodName){
        this.foodName = foodName;
    }
    abstract void prepareFood();
}
class Pizza extends Food{
    //constructor
    Pizza(){
        super("Pizza");
    }
    @Override
    void prepareFood(){
        System.out.println("Preparing " + foodName);
        System.out.println("Adding the chesse");
        System.out.println("Your Food " + foodName + " ready!");
    }
}
class Burger extends Food{
    Burger(){
        super("Burger");
    }
    @Override
    void prepareFood(){
        System.out.println("Preparing " + foodName);
        System.out.println("Adding the chesse");
        System.out.println("Your Food " + foodName + " ready!");
    }
}
public class foods{
    public static void main(String[] args){
        Pizza p = new Pizza();
        Burger b = new Burger();
        p.prepareFood();
        b.prepareFood();

    }
}
