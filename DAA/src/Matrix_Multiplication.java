import java.util.Scanner;
import java.util.Random;

public class Matrix_Multiplication {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the square matrix (N): ");
        int n = sc.nextInt();

        int[][] mat1 = new int[n][n];
        int[][] mat2 = new int[n][n];
        Random rand = new Random();

        // Auto-generate square matrices with random values (e.g., between 1 and 9)
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                mat1[i][j] = rand.nextInt(9) + 1;
                mat2[i][j] = rand.nextInt(9) + 1;
            }
        }

        System.out.println("\nMatrix 1:");
        printMatrix(mat1);

        System.out.println("Matrix 2:");
        printMatrix(mat2);

        int[] count = new int[1]; // Array to hold step count by reference

        // Call the multiplication method
        int[][] result = multiplication(mat1, mat2, count);

        System.out.println("Resulting Matrix:");
        printMatrix(result);

        System.out.println("Total Operations Count: " + count[0]);

        sc.close();
    }

    // Changed to static so it can be called directly from the static main method
    static int[][] multiplication(int[][] mat1, int[][] mat2, int[] count) {

        count[0]++;
        int Rmat1 = mat1.length;

        count[0]++;
        int Cmat1 = mat1[0].length;

        count[0]++;
        int Rmat2 = mat2.length;

        count[0]++;
        int Cmat2 = mat2[0].length; // Fixed: was previously mat2.length

        count[0]++;
        int[][] res = new int[Rmat1][Cmat2];

        count[0]++; // Initialization of i
        for(int i = 0; i < Rmat1; i++){
            count[0]++; // Condition check i < Rmat1

            count[0]++; // Initialization of j
            for(int j = 0; j < Cmat2; j++){
                count[0]++; // Condition check j < Cmat2

                count[0]++;
                res[i][j] = 0;

                count[0]++; // Initialization of k
                for(int k = 0; k < Cmat1; k++){
                    count[0]++; // Condition check k < Cmat1

                    count[0]++;
                    count[0]++;
                    count[0]++;
                    count[0]++; // Simulating the array access, multiplication, and addition
                    res[i][j] += mat1[i][k] * mat2[k][j];

                    count[0]++; // Increment k
                }
                count[0]++; // Final condition check failure for k loop

                count[0]++; // Increment j
            }
            count[0]++; // Final condition check failure for j loop

            count[0]++; // Increment i
        }
        count[0]++; // Final condition check failure for i loop

        count[0]++; // Return statement
        return res;
    }

    // Helper method to print matrices beautifully
    static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println();
    }
}