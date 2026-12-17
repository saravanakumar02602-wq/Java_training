import java.util.Scanner;
public class practice {
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Purchase amount: ");
        double amount = sc.nextDouble();
        System.out.print("Enter the membership type (Premium/Regular) : ");
        String MS = sc.next();
        if (amount >= 5000){
            if (MS.equals("Premium")){
                double discount = amount * 0.2;
                amount = amount - discount;
                System.out.println("You will get the discount of 20% .");
                System.out.println("Finally amount is " + amount);
            }
            if (MS.equals("Regular")){
                double discount = amount * 0.1;
                amount = amount - discount;
                System.out.println("You will get the discount of 10% .");
                System.out.println("Finally amount is " + amount);
            }
        }
        else if ((amount >= 2000) && (amount<4999)){
            double discount = amount * 0.05;
            amount = amount - discount;
            System.out.println("You will get the discount of 5% .");
            System.out.println("Finally amount is " + amount);
        }

        else{
            if (amount<2000){
                System.out.println("Finally amount is " + amount);
            }
        }
        sc.close();


    }
}
