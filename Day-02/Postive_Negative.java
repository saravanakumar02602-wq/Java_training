import java.util.Scanner;
public class Postive_Negative {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = sc.nextInt();
        if (number>=0){
            System.out.println("The Number is positive.");
        }
        else{
            System.out.println("The Number is Negative.");
        }
        sc.close();
    }
}
