import java.util.Scanner;
public class method_07 {
    static int number(int a){
        if (a%2 == 0){
            return 1;
        }
        else{
            return 0;
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int result = number(num);
        if (result == 1){
            System.out.println("The Number Even.");
        }
        else{
            System.out.println("The Number Odd.");
        }
        sc.close();
    }
}
