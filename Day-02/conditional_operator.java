import java.util.Scanner;
public class conditional_operator {
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mark: ");
        int mark = sc.nextInt();
        String result = (mark >= 35) ? "Pass" : "Fail";
        System.out.println(result);
        sc.close();
    }
    
}
