import java.util.Scanner;
public class Voting {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Age: ");
        int age = sc.nextInt();

        System.out.println("Enter your citizenship:");
        String citizenship = sc.next();

        if (age >= 18 && citizenship.equals("India")){
            System.out.println("They are Eligible for voting.");
        }
        else{
            System.out.println("They are Not Eligible for voting.");
        }
        sc.close();

    }
}
