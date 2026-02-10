package DSA.src;

import java.util.Scanner;

public class staticSlidingWindow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int n = sc.nextInt();
        int sum = 0;
        int[] arr = new int[n];
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0;i<k;i++){
            sum += arr[i];
        }
        int max =sum;
        for(int i=k;i<arr.length;i++){
            sum += arr[i] - arr[i-k];
            max = Math.max(sum,max);
        }
        System.out.println(max);
    }
}
