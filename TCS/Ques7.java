package TCS;

import java.util.Arrays;
import java.util.Scanner;

public class Ques7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();

        rotate(arr,k);

        System.out.println(Arrays.toString(arr));

    }
    static void rotate(int[] arr, int k){
        int len = arr.length;

        k = k % len;

        reverse(arr, 0, len-1);
        reverse(arr, 0, k-1);
        reverse(arr, k, len-1);

    }

    static void reverse(int[] arr, int start, int end ){
        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
}
