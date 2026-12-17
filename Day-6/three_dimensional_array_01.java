import java.util.Scanner;
public class three_dimensional_array_01 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Section: ");
        int sec = sc.nextInt();
        System.out.print("Enter the rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter the columns: ");
        int columns = sc.nextInt();
        // create 3D array
        int[][][] arr = new int [sec][rows][columns];
        //Get input to the array
        System.out.println("Enter the array elements: ");
        for (int i = 0; i < sec; i++ ){
            for (int j = 0; j < rows; j++){
                for (int k = 0; k < columns; k++){
                    arr[i][j][k] = sc.nextInt();
                }
            }
        }
        System.out.println();
        //displaying the array
        for (int i = 0 ; i < sec; i++){
            for(int j = 0; j < rows; j++){
                for(int k = 0; k < columns; k++){
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();
            }
        }
        sc.close();
    }
}
