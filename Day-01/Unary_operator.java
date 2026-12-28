public class Unary_operator {
    public static void main(String[] args){
        int a = 60;
        //System.out.println(+a);
        //System.out.println(-a);
        
        boolean haspass = true;
        //System.out.println(!haspass);
        a++;
        System.out.println("post increment:"+a);
        ++a;
        System.out.println("pre increment:"+ a);
        a--;
        System.out.println("post decrement:"+a);
        --a;
        System.out.println("pre decrement:"+ a);
    }
}
