class constructor_5 {
    private String name;
    private int marks;

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setMarks(int marks){
        if(marks > 0 && marks <= 100){
            this.marks = marks;
        }
        else{
            System.out.println("Invaild Marks");
        }
    }
    public int getmarks(){
        return marks;
    }
}

public class constructor_05{
    public static void main(String[] args){
        constructor_5 c1 = new constructor_5();
        c1.setMarks(90);
        c1.setName("Gojo");
        System.out.println("Name: " + c1.getName());
        System.out.println("Marks: " + c1.getmarks());
    }
}
