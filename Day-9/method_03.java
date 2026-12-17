import java.util.Scanner;
public class method_03 {
    //static method
    static void displaygrade(int a){
        if (a>90){
            System.out.println("A+");
        }
        else if (a>80 && a<90){
            System.out.println("A");
        }
        else if(a>60 && a<80){
            System.out.println("B");
        }
        else if(a>50 && a<60){
            System.out.println("C");
        }
        else{
            System.out.println("F");
        }
    }
    String name;
    //instance method
    void displayName(){
        System.out.println("Student Name: " + name);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String n = sc.nextLine();
        int num = sc.nextInt();
        // create the object
        method_03 s1 = new method_03();
        s1.name = n;
        //accessing the instance method
        s1.displayName();

        //accessing the static method
        method_03.displaygrade(num);
        sc.close();
    }
}

