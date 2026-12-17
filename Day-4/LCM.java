import java.util.Scanner;
public class LCM {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        System.out.print("Enter the number:");
        int b = sc.nextInt();
        int c = a;
        int d = b;

        while (b!=0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        int lcm = (c*d)/a;
        System.out.println(lcm);
    }
}
