import java.util.Scanner;
public class array_05 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the array size: ");
        int s = sc.nextInt();
        int[] arr = new int[s];
        for (int i= 0; i<s; i++){
            System.out.print("Enter the Number: ");
            arr[i] = sc.nextInt();
        }
        System.out.println("Finally array element are ");
        for (int i = 0; i < s; i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
}
