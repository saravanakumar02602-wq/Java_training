public class Swap_two_numbers {
    public static void main(String[] args){
        int a = 10;
        int b = 20;
        int c = a ;
        System.out.println("Before Swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        a = b;
        b = c;
        System.out.println("After swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

    }
}
