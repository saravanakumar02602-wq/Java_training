public class execption_01 {
    public static void main(String[] args){
        int[] numbers = {10, 20, 30};
        try{
            int result = 10/0;
            System.out.println(result);
        }
        catch(ArithmeticException e){
            System.out.println("Cannot divisible by zero");
        }

        try{
            System.out.println(numbers[5]);
        }
        
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invaild Array index");
        }
        System.out.println("Program completed.");
    }
}
