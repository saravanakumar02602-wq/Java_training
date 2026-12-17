import java.util.Scanner;
public class StudentDetails {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Name: ");
        String name = sc.nextLine();
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        System.out.print("Enter your mark: ");
        double marks = sc.nextDouble();
        System.out.println(name);
        System.out.println(age);
        System.out.println(marks);
        sc.close();
    }
}
