public class student {
    double total (double mark1, double mark2, double mark3,double mark4){
        double t = mark1 + mark2 + mark3 + mark4;
        return t/4;
    }
    double total (double mark1, double mark2, double mark3){
        double t = mark1+mark2+mark3;
        return t/3;
    }
    int  total(int mark1, int mark2, int mark3){
        int t = mark1 + mark2 + mark3;
        return t/3;
    }
    int total(int mark1, int mark2, int mark3, int mark4){
        int t = mark1 + mark2 + mark3 + mark4;
        return t/4;
    }

    double total(int mark1 , double mark2, int mark3){
        double t = mark1 + mark2 + mark3;
        return t/3;
    }
     double total(double mark1 , int mark2, int mark3){
        double t = mark1 + mark2 + mark3;
        return t/3;
    }
     double total(int mark1 , int mark2, double mark3){
        double t = mark1 + mark2 + mark3;
        return t/3;
    }
     double total(double mark1 , double mark2, int mark3){
        double t = mark1 + mark2 + mark3;
        return t/3;
    }
}
class Main_08{
    public static void main(String[] args){
        student s1 = new student();
        System.out.println("Average: " + s1.total(90, 80, 75));
        System.out.println("Average: " + s1.total(90.0,85.5,90));
        System.out.println("Average: " +  s1.total(90,90,80,78));
    }
} 
