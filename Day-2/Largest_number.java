import java.util.Scanner;
public class Largest_number {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number1: ");
        int num1 = sc.nextInt();
        System.out.print("Enter a number2: ");
        int num2 = sc.nextInt();
        if (num1>num2){
            System.out.println("Largest number is " + num1);
        }
        if (num2>num1){
            System.out.println("Largest number is " + num2);
        }
        if (num1==num2){
            System.out.println("Both Number are equal.");
        }
        sc.close();
    }
}
