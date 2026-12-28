import java.util.Scanner;
public class execption_04 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double amount = sc.nextDouble();
        double widthdrawal = sc.nextDouble();
        if (widthdrawal <= 0){
            throw new IllegalArgumentException("Invaild withdrawal amount");
        }
        if (widthdrawal > amount){
            throw new IllegalArgumentException ("Insufficient balance");
        }
        System.out.println("Balance: " + (amount-widthdrawal));
        System.out.println("Widthdrawal: " + widthdrawal);
        sc.close();
    }
}
