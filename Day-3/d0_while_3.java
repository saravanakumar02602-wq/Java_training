import java.util.Scanner;
public class d0_while_3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choice;
        do{
            System.out.println("--Menu--");
            System.out.println("1. Home");
            System.out.println("2. Profile");
            System.out.println("3. settings");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch(choice){
                case 1:
                    System.out.println("You are in Home screen you can see the task.");
                    break;
                case 2:
                    System.out.println("You are in Profile you can change personal information.");
                    break;
                case 3:
                    System.out.println("You are settings change basic tools for your work");
                    break;
                case 4:
                    choice = 0;
                    System.out.println("Now this process is closing....");
                    break;
                default:
                    System.out.println("Invalid Input. Try again!");

            }
        }while(choice != 0);

        sc.close();
    }
}
