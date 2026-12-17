public class Logical_operator {
    public static void main(String[] args){
        int attendance = 80;
        boolean freepaid = true;
        System.out.println(attendance >= 75 && freepaid);//AND

        boolean hasID = false;
        boolean haspass = true;
        System.out.println(hasID || haspass);//OR

        boolean isAbsent = false;
        System.out.println(!isAbsent);//NOT
    } 
}
