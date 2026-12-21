class bank{
    String name;
    long accountno;
    long phoneno;
    double balance;
    String address;

    void bankdetails(){
        System.out.println(" Name:" + name);
        System.out.println(" Account Number: " + accountno);
        System.out.println(" Phone Number: " + phoneno);
        System.out.println("Balance: " + balance);
        System.out.println("Address : " + address);
    }
public static void main(String[] args){
    bank b1 = new bank();
    b1.name = "Gojo";
    b1.accountno = 1290842849818123452L;
    b1.phoneno = 63852671829L;
    b1.balance = 1000000.00;
    b1.address = "Tokyo Jujutsu High school";
    b1.bankdetails();

}
}