public class stringbuilder {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World!");
        System.out.println(sb);
        //insert() in string
        sb.insert(5,"o");
        System.out.println(sb);
        sb.insert(6,"o");
        System.out.println(sb);
        //delete() in string
        sb.delete(5,7);
        System.out.println(sb);
        //delete single char in string
        sb.deleteCharAt(11);
        System.out.println(sb);
        //replace the world! into Java
        sb.replace(6,11,"Java");
        System.out.println(sb);
        //reverse the string
        sb.reverse();
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
        //find the length of string
        System.out.println(sb.length());
        //Access char in string
        System.out.println(sb.charAt(2));
        //check the capacity stringbuilder
        System.out.println(sb.capacity());
        
        sb.setCharAt(0,'h');
        System.out.println(sb);
    }
}
