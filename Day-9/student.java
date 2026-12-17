public class student {
    String name;
    int roll;
    int mark;
    void student_name(){
        System.out.println("Student Name: " + name);
    }
    void roll_number(){
        System.out.println("Roll Number: " + roll);
    }
    void mark(){
        System.out.println("mark: " + mark);
    }
    public static void main(String[] args){
        student s1 = new student();
        s1.name = "GOjO";
        s1.student_name();
        s1.roll = 01;
        s1.roll_number();
        s1.mark = 100;
        s1.mark();
    }
}
