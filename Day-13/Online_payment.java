abstract class order {
    double amount;
    order(double amount){
        this.amount = amount;
    }
    abstract void paymentmethod();
}

class UPIpayment extends order{
    UPIpayment(){
        super(12000.00);
    }
    @Override
    void paymentmethod(){
        System.out.printf("Amount: %.2f\n" , amount);
        System.out.println("Amount paided by UPI Payment.");
    }
}

class Creditcard extends order{
    Creditcard(){
        super(14500.00);
    }
    @Override
    void paymentmethod(){
        System.out.printf("Amount: %.2f\n" , amount);
        System.out.println("Amount paided by Creditcard Payment.");
    }
}

class NetBanking extends order{
    NetBanking(){
        super(15400.00);
    }
    @Override
    void paymentmethod(){
        System.out.printf("Amount: %.2f\n" , amount);
        System.out.println("Amount paided by NetBanking Payment.");
    }

}

public class Online_payment{
    public static void main(String[] args){
    UPIpayment u = new UPIpayment();
    Creditcard c = new Creditcard();
    NetBanking n = new NetBanking();
    u.paymentmethod();
    System.out.println();
    c.paymentmethod();
    System.out.println();
    n.paymentmethod();
    }

}