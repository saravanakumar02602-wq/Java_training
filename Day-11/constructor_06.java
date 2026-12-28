public class constructor_06 {
    private int salary = 3000;
    int age = 20;
    protected String dept = "IT";
    public String name = "XYZ";
    public void displayDetails(){
        System.out.println(salary);
        System.out.println(age);
        System.out.println(name);
        System.out.println(dept);
    }
}
class constructor_6{
    public static void main(String[] args){
        constructor_06 c6 = new constructor_06();
        c6.displayDetails();
        System.out.println("Name: " + c6.name);
        System.out.println("Age: " + c6.age);
        System.out.println("Department: " + c6.dept);

    }
}