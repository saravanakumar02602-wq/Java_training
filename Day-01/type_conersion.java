public class type_conersion {
    public static void main(String[] args){
        //widening casting 
        byte s = 21;
        short result = s;
        System.out.println(result);
        //Narrowing casting 
        short q = 2026;
        byte r = (byte)q;
        System.out.println(r);
    }
}
