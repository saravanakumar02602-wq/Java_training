import java.util.Scanner;
public class Transpose_Matrix {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter the columns: ");
        int columns = sc.nextInt();
        int[][] original = new int[rows][columns];
        System.out.println("Enter the Matrix values: ");
        for (int i = 0; i < rows; i++){
            for(int j = 0; j < columns; j++){
                original[i][j] = sc.nextInt();
            }
        }
        int[][] transpose = new int [columns][rows];
        for(int i = 0; i < columns; i++){
            for(int j = 0; j < rows; j++){
                transpose[i][j] = original[j][i];
            }
        }
        System.out.println("Transpose Matrix:");
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < columns; j++){
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
