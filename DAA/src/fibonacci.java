import java.util.Scanner;

public class fibonacci {

    static int count = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the No. of Elements:");
        int n = sc.nextInt();

        System.out.println("N -> " + n);
        System.out.println("For Recursive case: ");
        recursiveFibonacci(n);
        System.out.println("count:  " + count);

        System.out.println("For Iterative case: ");
        iterativeFibonacci(n);
    }

    public static int recursiveFibonacci(int n){
        count++;
        if(n <= 0)return 0;
        if(n <= 0)return 0;
        return recursiveFibonacci(n-1) + recursiveFibonacci(n-2);
    }

    public static int iterativeFibonacci(int n){
        int iCount = 0;
        int res = 1;

        iCount++;
        for(int i = 1; i <= n; i++){ // Fixed: starts at 1, goes up to n
            iCount++; // Count loop check
            res *= i;
            iCount++; // Count multiplication assignment
        }
        iCount++; // Count final failed check to exit loop

//        System.out.println("Result: " + res);
        System.out.println("Count:  " + iCount);
        return res;
    }


}
