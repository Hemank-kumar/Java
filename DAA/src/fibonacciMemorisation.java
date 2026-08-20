
import java.util.Arrays;
import java.util.Scanner;

public class fibonacciMemorisation {
    static int count = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int[] memo = new int[ n + 1];
        Arrays.fill(memo,-1);
        mFibonnaci(n,memo);
        System.out.println("Recursive Fibonacci usind Memorisation: ");
        System.out.println("Count :" + count);
    }

    public static int mFibonnaci(int n, int[] memo){
        count++;

        if(n <= 0 || n == 1)return n;

        if(memo[n] != -1){
            return memo[n];
        }

        memo[n] = mFibonnaci(n - 1, memo) + mFibonnaci(n - 2, memo);
        return memo[n];
    }
}
