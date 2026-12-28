import java.util.Scanner;
class Insufficient extends Exception{
    Insufficient(String message){
        super(message);
    }
}
public class Main_01{
    static void balance(double balance, double amount) throws Insufficient{
        if (amount <= 0 || amount>balance){
            throw new Insufficient("ERROR: Insufficient bank balance");
        }
        System.out.println("Balance: " + balance);
        System.out.println("Withdrawal:" + amount);
        System.out.println("Current Balance: " + (balance-amount));
    }
    static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the balance: ");
        double balance = sc.nextDouble();
        System.out.print("Enter the withdrawal: ");
        double amount = sc.nextDouble();
        try{
            balance(balance, amount);
        }
        catch(Insufficient e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}