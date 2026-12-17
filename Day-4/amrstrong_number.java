import java.util.Scanner;
public class amrstrong_number {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number:");
        int num = sc.nextInt();
        int count = 0;
        int sum = 0;
        int temp1 = num;
        while (temp1!=0){
            temp1 = temp1 /10;
            count++;
        }
        int temp = num;
        while (temp != 0){
            int digit = temp % 10;
            sum = sum + (int) Math.pow(digit,count);
            temp = temp/10;
        }
        if (num == sum){
            System.out.println(num + " is a Armstrong Number.");
        }
        else{
            System.out.println(num + " is not a Armstrong Number.");
        }
    }
}
