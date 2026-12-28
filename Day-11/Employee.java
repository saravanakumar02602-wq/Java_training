public class Employee {
    String name;
    int id;
    double salary;

    // Parameterized Constructor
    Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    void employee_name() {
        System.out.println("Employee Name: " + name);
    }

    void employee_id() {
        System.out.println("Employee ID: " + id);
    }

    void employee_salary() {
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("GOjO", 101, 55000.50);
        
        e1.employee_name();
        e1.employee_id();
        e1.employee_salary();
    }
}
