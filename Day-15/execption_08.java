import java.util.Scanner;
public class execption_08 {
    static void divide(int num1,int num2) throws ArithmeticException{
        if (num2 == 0){
            throw new ArithmeticException("The Number cannot be divisble by zero");
        }
        System.out.println("Division: " + (num1/num2));
    }
    static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter a Number: ");
        int num2 = sc.nextInt();
        try{
            divide(num1, num2);
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
