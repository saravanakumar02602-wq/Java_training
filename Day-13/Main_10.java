abstract class Animal {
    abstract void sound();    
}
class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog barks");
    }
}
class Cat_01 extends Animal{
    @Override
    void sound(){
        System.out.println("Cat Meows");
    }
}
public class Main_10{
    public static void main(String[] args){
        Dog d = new Dog();
        Cat_01 c = new Cat_01();
        d.sound();
        c.sound();
    }
}