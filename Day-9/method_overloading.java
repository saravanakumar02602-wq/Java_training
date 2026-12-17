public class method_overloading {
    static int multiplication(int a, int b){
        return a*b;
    }
    static int multiplication(int a, int b, int c){
        return a*b*c;
    }
    static double multiplication(double a, double b){
        return a*b;
    }
    public static void main(String[] args){
        System.out.println(multiplication(10,20));
        System.out.println(multiplication(10,20,30));
        System.out.println(multiplication(10.5,20.67));
    }
}
