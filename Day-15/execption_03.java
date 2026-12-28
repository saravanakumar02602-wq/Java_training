
import java.util.Scanner;

public class execption_03 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Program started.");
            
            try {
                System.out.print("Salary: ");
                double salary = sc.nextDouble();
                
                System.out.print("Bonus: ");
                double bonus = sc.nextDouble();
                
                System.out.println("Final Salary: " + (salary + bonus));
            } catch (Exception e) {
                System.out.println("Invalid input datatype");
            }
            
        } catch (Exception e) {
            System.out.println("Final salary cannot be calculated");
        }
    }
}

