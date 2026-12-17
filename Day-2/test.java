import java.util.Scanner;
public class test{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Favourite Food: ");
        String Food = sc.nextLine();
        System.out.print("Favourite Colour:");
        String Colour = sc.nextLine();
        System.out.print("Favourite anime Character: ");
        String anime = sc.nextLine();
        System.out.print("Luck Number: ");
        int number = sc.nextInt();
        System.out.println(Food);
        System.out.println(Colour);
        System.out.println(anime);
        System.out.println(number);
        sc.close();
    }
}
