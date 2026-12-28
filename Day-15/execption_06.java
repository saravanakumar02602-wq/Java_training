import java.util.Scanner;
public class execption_06 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int quantity = sc.nextInt();
        int price = 100;
        if (quantity <= 0){
            throw new IllegalArgumentException("Product must greater than zero");
        }
        int total_price = price*quantity;
        System.out.println("Total amount: " + total_price);
        sc.close();
    }
}