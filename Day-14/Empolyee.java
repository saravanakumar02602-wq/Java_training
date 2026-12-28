abstract class Employee {
    String name;
    int emp_id;
    void work(){
        System.out.println("Work started");
    }
    abstract void exp();
}
class Manager extends Employee{
    void exp(){
        System.out.println("Manager: 20 years");
    }
}
class HR extends Employee{
    void exp(){
        System.out.println("HR: 7 years");
    }
}
class junior extends Employee{
    void exp(){
        System .out.println("Junior: 2 years");
    }
}
class Main_05{
    public static void main(String[] args){
        Manager m = new Manager();
        HR hr = new HR();
        junior j = new junior();
        m.exp();
        hr.exp();
        j.exp();
    }
}