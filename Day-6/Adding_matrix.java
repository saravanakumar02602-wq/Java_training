import java.util.Scanner;
public class Adding_matrix {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter the columns: ");
        int columns = sc.nextInt();

        // create a 2D Array
        int[][] a = new int[rows][columns];
        int[][] b = new int[rows][columns];
        int[][] c = new int[rows][columns];

        //Get the input for a matrix
        System.out.println("Enter the element for matrix a: ");
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < columns; j++){
                a[i][j] = sc.nextInt();
            }
        }

        //Get the input for b matrix
        System.out.println("Enter the element for matrix b: ");
        for(int i = 0 ; i < rows; i++){
            for(int j = 0; j < columns; j++){
                b[i][j] = sc.nextInt();
            }
        }

        //Adding the matrix
        for(int i = 0 ; i < rows; i++){
            for(int j = 0; j < columns; j++){
                c[i][j] = a[i][j] + b[i][j];
            }
        }

        //Display the matrix
        System.out.println("Finally Matrix is");
        for(int i = 0; i < rows; i++ ){
            for(int j = 0; j < columns ; j++){
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
    
}
