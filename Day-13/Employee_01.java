public class Employee_01 {
    void calculateBonus(double salary) {
        System.out.println("Employee bonus");
    }
}

class Manager_01 extends Employee_01 {
    @Override
    void calculateBonus(double salary) {
        super.calculateBonus(salary);
        double bonus = salary * 0.15;
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total salary: " + (salary + bonus));
    }
}

class Test{
    public static void main(String[] args) {
        Manager_01 m = new Manager_01();
        m.calculateBonus(150000);

    }
}       
