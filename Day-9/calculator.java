public class calculator {
    static void add(int a, int b){
        System.out.println("Addition: " + a+b);
    }
    static void sub(int a, int b){
        System.out.println("Subtraction: " + (a-b));
    }
    static void mul(int a, int b){
        System.out.println("Multiplication: " + a*b);
    }
    static void div(int a, int b){
        System.out.println("Division:" + a/b);
    }
    public static void main(String[] args){
        add(5,6);
        sub(5,6);
        mul(5,6);
        div(5,6);
    }
}
