package Matrix;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class matrixSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();

        int[][] mat1 = new int[r1][c1];
        int[][] mat2 = new int[r2][c2];
        int[][] resMat = new int[r1][c1];

        for(int i = 0;i<r1;i++){
            for(int j = 0;j<c1;j++){
                mat1[i][j] = sc.nextInt();
            }
        }

        for(int i = 0;i<r2;i++){
            for(int j = 0;j<c2;j++){
                mat2[i][j] = sc.nextInt();
            }
        }

        if(r1 == r2 && c1==c2){
            for(int i = 0;i<r1;i++){
                for(int j = 0;j<c1;j++){
                    resMat[i][j] = mat1[i][j] + mat2[i][j];
                }
            }
        }

        for(int i = 0;i<r1;i++){
            for(int x : resMat[i]){
                System.out.print(x + " ");
            }
            System.out.println();
        }

    }
}
