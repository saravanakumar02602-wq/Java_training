import java.util.Scanner;
class InvaildMarksExecption extends Exception{
    InvaildMarksExecption(String Message){
        super(Message);
    }
}
public class Main_02{
    static void checkmarks(double mark) throws InvaildMarksExecption{
        if(mark < 0 || mark > 100){
            throw new InvaildMarksExecption(" ERROR: Mark is Invaild, enter the correct mark between 1 and 100");
        }

        if(mark > 50){
            System.out.println("You are Passed...");
        }
        if(mark <50){
            System.out.println("You are failed...");
        }
    }
    static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mark: ");
        double marks = sc.nextDouble();
        try{
            checkmarks(marks);
        }
        catch(InvaildMarksExecption e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}