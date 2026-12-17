import java.util.Scanner;
public class largest_three {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number1: ");
        int num1 = sc.nextInt();
        System.out.println("Enter a Number2: ");
        int num2 = sc.nextInt();
        System.out.println("Enter a Number3: ");
        int num3 = sc.nextInt();
        if (true){
            if((num1>num3) && (num1>num2)){
                System.out.println("Largest Number:" + num1);
            }
            if((num3>num1) && (num3>num2)){
                System.out.println("Largest Number:" + num3);
            }
        }
        else{
            System.out.println("Largest Number:" + num2);
        }
        sc.close();
    }
}
