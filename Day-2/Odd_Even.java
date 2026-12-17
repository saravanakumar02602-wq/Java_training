import java.util.Scanner;
public class Odd_Even {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int num = sc.nextInt();
        String result = (num % 2 == 0)? "Even" : "Odd";
        System.out.println(result);
       sc.close();
    }
}
