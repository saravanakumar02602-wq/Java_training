import java.util.Scanner;
public class fibonacci {
    static Scanner sc = new Scanner(System.in);
    static int fib(int n){
        if (n<=1){
            return n;
        }
        return fib(n-1) + fib(n-2);
    }
    public static void main(String[] args){
        System.out.print("Enter the number:");
        int num = sc.nextInt();
        int result = fib(num);
        System.out.println(result);
    }
}
