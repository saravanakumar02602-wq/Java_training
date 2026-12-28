class Employee {
    void displayemp(String n, String m, double s){
        System.out.println("Emp_id: " + n);
        System.out.println("Name: " + m);
        System.out.println("Salary: " + s);
        System.out.println();
    }
}

class developer extends Employee{

}
class Manager extends Employee{

}

public class Main{
    public static void main(){
        developer d = new developer();
        Manager m = new Manager();
        d.displayemp("DM0034","Ram",15000.00);
        m.displayemp("MD0043", "Vijay", 123000.00);
    }
}