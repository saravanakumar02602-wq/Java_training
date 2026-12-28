class Animal {
    void eat(){
        System.out.println("Animals is eating");
    }
}
class dog extends Animal{
    void bark(){
        System.out.println("Dog is barking");
    }
} 
public class Main_01(
    public static void main(String[] args){
        dog d = new dog();
        d.eat();
        d.bark(); 
    }
)