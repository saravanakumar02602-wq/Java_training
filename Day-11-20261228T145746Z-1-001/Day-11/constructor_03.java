class constructor_3 {
    private int marks = 83;
    public void displayMarks(){
        System.out.println("Student Mark: " + marks);
    }
}
public class constructor_03{
    public static void main(String[] args){
        constructor_3 c1 = new constructor_3();
        //s1.marks = 105 so we cannot modify the private so this use of private 
        c1.displayMarks();
    }
}
