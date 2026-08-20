import java.util.Scanner;

public class factorial {
    static int count = 0;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the No. of factorials:");
        int n = sc.nextInt();
//        int[] arr = new int[size];
//        for(int i = 0; i < size; i++){
//            arr[i] = i+1;
//        }
        System.out.println("N -> " + n);
        System.out.println("For Recursive case: ");
        recursiveFactorial(n);
        System.out.println("count:  " + count);

//        for(int i = 0; i < size; i++){
//            arr[i] = (int) (Math.random()*100);
//        }

        System.out.println("For Iterative case: ");
        iterativeFactorial(n);
        ;


//        for(int i = 0; i < size; i++){
//            arr[i] = size-i;
//        }

//        System.out.println("For worst case: ");
//        recursiveFactorial(n);
//        System.out.println("count:  " + count);
    }


    public static int recursiveFactorial(int n){

        if(n==1 || n==0)return 1;
        count++;
        return n*recursiveFactorial(n - 1);
    }


    public static int iterativeFactorial(int n){
        int iCount = 0;
        int res = 1;
        for(int i = 0;i<n;i++){
            iCount++;
            iCount++;
            res *= i;
            iCount++;
        }
        iCount++;
        System.out.println("Count:  " + iCount);
        return res;
    }
}
