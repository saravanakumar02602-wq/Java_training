public class BankAccount {
    private double balance;

    public void desposit(double amount){
        if (amount > 0){
            balance = balance + amount;
            System.out.println("Amount desposited Amount: " + amount);
        }
        else{
            System.out.println("Invaild deposited amount");
        }
    }

    public void withdraw(double amount){
        if (amount > 0 && amount <= balance){
            balance = balance - amount;
            System.out.println("Amount withdraw amount: " + amount);
        }
        else{
            System.out.println("Invaild withdraw amount");
        }
    }

    public void display(){
        System.out.println("The current Bank Balance: " + balance);
    }

    public static void main(String[] args){
        BankAccount b1 = new BankAccount();
        b1.desposit(6000);
        b1.withdraw(3000);
        b1.display();
    }
}
