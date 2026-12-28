import java.util.Scanner;
class Payment {
    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    void processPayment() {
        System.out.println("Payment");
    }
}

class UPIPayment extends Payment {
    UPIPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("UPI Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using UPI");
    }
}

class CreditCardPayment extends Payment {
    CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("Credit Card Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Credit Card");
    }
}

class CashPayment extends Payment {
    CashPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("Cash Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Cash");
    }
}

public class Main_03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount =  sc. nextDouble();
        sc.nextLine();
        String method = sc.nextLine();
        Payment p;
        if (method.equals("UPI")){
            p = new UPIPayment(amount);
            p.processPayment();
        }
        if(method.equals("Creditcard")){
            p = new CreditCardPayment(amount);
            p.processPayment();
        }
        if(method.equals("Cashpayment")){
            p = new CashPayment(amount);
            p.processPayment();
        }
        sc.close();
    }
}