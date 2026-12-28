public class payment {
    void pay(String mode, double amount) {
        System.out.println("Paying: " + amount + " via " + mode);
    }

    public static void main(String[] args) {
        payment p = new Upipayment();
        p.pay("UPI", 500.0);
    }
}

class Upipayment extends payment {
    @Override
    void pay(String mode, double amount) {
        System.out.println("Paying via UPI: " + amount + " (mode: " + mode + ")");
    }
}
