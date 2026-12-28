public class constructor_overloading {
    String name;
    int age;
    String department;

    constructor_overloading(){
        name = "Unknown";
        age = 0;
        department = "Not assign";
    }
    constructor_overloading(String n){
        name = n;
        age = 20;
        department = "CSC";
    }
    constructor_overloading(String n , int num){
        name = n;
        age = num;
        department = "EEE";
    }
    constructor_overloading(String n , int num , String dept){
        name = n;
        age = num;
        department = dept;
    }
    void display(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
    }
    

    public static void main(String[] args){
        constructor_overloading c1 = new constructor_overloading();
        constructor_overloading c2 = new constructor_overloading("SK");
        constructor_overloading c3 = new constructor_overloading("RAM" , 21);
        constructor_overloading c4 = new constructor_overloading("Gojo", 18, "AI&DS");
        c1.display();
        System.out.println();
        c2.display();
        System.out.println();
        c3.display();
        System.out.println();
        c4.display();

    }
}
