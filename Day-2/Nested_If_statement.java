import java.util.Scanner;
public class Nested_If_statement {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mark: ");
        int mark =sc.nextInt();
        if (mark>=35){
            if (mark>=85){
                System.out.println("Passed with Distinction.");
            }
            else{
                System.out.println("Passed No Distinction");
            }
        }else{
            System.out.println("Fail");
        }
        sc.close();
    }
}

