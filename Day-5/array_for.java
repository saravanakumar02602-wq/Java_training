public class array_for {
    public static void main(String[] args){
        System.out.println("Method - 1");
        int [] a = {10, 20, 30};
        for (int i = 0; i < a.length; i++){
            System.out.println(a[i]);
        }
        System.out.println();
        System.out.println("Method - 2");
        int[] b = new int [3];
        b[0] = 50;
        b[1] = 60;
        b[2] = 70;
        for (int j = 0; j < b.length; j++){
            System.out.println(b[j]);
        }

    }
}
