import java.util.Scanner;
public class two_dimensional_array {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the rows: ");
        int rows = sc.nextInt();
        
        System.out.print("Enter the columns: ");
        int columns = sc.nextInt();
        
        // Create the 2D array
        int[][] arr = new int[rows][columns];

        //get the array elements
        System.out.println("Enter the Array element");
        for (int i = 0; i < rows; i++){
            for (int j = 0; j < columns; j++){
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }

        //display the array elements
        System.out.println("Array element are");
        for(int i = 0; i<rows; i++){
            for(int j = 0 ; j<columns; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
