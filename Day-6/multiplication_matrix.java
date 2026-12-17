import java.util.Scanner;
public class multiplication_matrix {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the for first matrix");
        System.out.print("Enter the rows: ");
        int r1 = sc.nextInt();
        System.out.print("Enter the columns: ");
        int c1 = sc.nextInt();

        System.out.println("Enter the for Second matrix");
        System.out.print("Enter the rows: ");
        int r2 = sc.nextInt();
        System.out.print("Enter the columns: ");
        int c2 = sc.nextInt();

        int[][] A = new int[r1][r2];
        int[][] B = new int[r1][r2];
        int[][] C = new int[r1][c2];

        if (r1 != c2){
            System.out.println("Matrix mulitplication is Not possible.");
        }
        else if (r1 == c2){
            System.out.println("Enter the matrix value of A:");
            for (int i = 0; i < r1; i++){
                for(int j = 0; j < c1; j++){
                    A[i][j] = sc.nextInt();
                }
            }
            System.out.println("Enter the matrix value of B:");
            for (int i = 0; i < r2; i++){
                for(int j = 0; j < c2; j++){
                    B[i][j] = sc.nextInt();
                }
            }
            for(int i = 0; i < r1; i++){
                for(int j = 0; j < c2; j++){
                    C[i][j] = 0;
                    for (int k = 0 ; k < c1; k++){
                        C[i][j] += A[i][k] * B[k][j];
                    }
                }
            }
            for (int i = 0; i < r1; i++){
                for(int j =0; j < c2; j++){
                    System.out.print(C[i][j] + " ");
                }
                System.out.println();
            }

        }
        sc.close();
    }
}
