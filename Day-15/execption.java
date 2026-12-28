

public class execption {
    public static void main(String[] args){
        try{
            int a = 10 / 0;
            System.out.println(a);
        }
        catch(ArithmeticException a){
            System.out.println("It is not divisble");
        }
    }
}
