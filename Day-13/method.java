public class method {
    int add(int a, int b){
        return a+b;
    }
    int add(int a, int b, int c){
        return a+b+c;
    }
    double add(double a, double b){
        return a+b;
    }
    double add(double a, double b, double c){
        return a+b+c;
    }
    double add(int a, double b){
        return a+b;
    }
    double add(double a, int b){
        return a+b;
    }
}
class Main_06{
public static void main(String[] args){
    method m = new method();
    System.out.println(m.add(10.8,12));
    System.out.println(m.add(10,20));
    System.out.println(m.add(10.2,20.3,30.4));
    System.out.println(m.add(10,20,30));
    System.out.println(m.add(10,20.3));
    System.out.println(m.add(10.2,20.3));

}}