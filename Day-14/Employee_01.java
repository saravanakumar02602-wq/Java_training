import java.util.Scanner;
public class Employee_01 {
    protected String name;
    protected double baseSalary;
    Employee_01(String name, double baseSalary){
        this.name = name;
        this.baseSalary = baseSalary;
    }
    double calculateSalary(){
        return 0;
    }
}
class Manager_01 extends Employee_01{
    double Total;
    Manager_01(String name, double baseSalary){
        super(name,baseSalary);
    }
    @Override
    double calculateSalary(){
        Total = (baseSalary * 0.2);
        return Total;
    }
}
class Intern extends Employee_01{
    double Total;
    Intern(String name, double baseSalary){
        super(name,baseSalary);
    }
    @Override
    double calculateSalary(){
        Total = (baseSalary * 0.5);
        return Total;
    }
}
class Employees extends Employee_01{
    double Total;
    Employees(String name, double baseSalary){
        super(name,baseSalary);
    }
    @Override
    double calculateSalary(){
        Total = baseSalary;
        return Total;
    }
}

class Main_08{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        String[] arr = new String[N];

        for(int i = 0; i < N; i++){
            sc.nextLine();
            String position = sc.nextLine();
            String name = sc.nextLine();
            double baseSalary = sc.nextDouble();
            if (position.equals("M")) {
                Manager_01 m = new Manager_01(name, baseSalary);
                arr[i] = String.format("M %s %.2f", name, m.calculateSalary());
            } 
            else if (position.equals("I")) {
                    Intern I = new Intern(name, baseSalary);
                    arr[i] = String.format("I %s %.2f", name, I.calculateSalary());
            } 
            else if (position.equals("E")) {
                Employees e = new Employees(name, baseSalary);
                arr[i] = String.format("E %s %.2f", name, e.calculateSalary());
            }

        }
            for (int j = 0; j<N;j++){
                System.out.println(arr[j]);
            }
        
    }
}
