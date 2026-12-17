import java.util.Scanner;
public class If_else_Statement {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mark: ");
        int mark =sc.nextInt();
        if (mark>=35){
            System.out.println("Pass");
        }
        else{
            System.out.println("Fail");
        }
        sc.close();
    }
}