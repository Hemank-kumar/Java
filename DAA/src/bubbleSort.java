import java.util.Arrays;
import java.util.Scanner;

public class bubbleSort {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < size; i++){
            arr[i] = i+1;
        }
        System.out.println("N - " + size);
        System.out.println("For best case: ");
        bubble(arr, size);

        for(int i = 0; i < size; i++){
            arr[i] = (int) (Math.random()*100);
        }

        System.out.println("For average case: ");
        bubble(arr, size);


        for(int i = 0; i < size; i++){
            arr[i] = size-i;
        }

        System.out.println("For worst case: ");
        bubble(arr, size);

//        System.out.println("Enter the elements of the array:");

        // Best Case Inputs
//        int[] arr = new int[]{1,2,3,4,5};
//        int[] arr = new int[]{1,2,3,4,5,6,7,8,9,10};
//        int[] arr = new int[]{1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
//        int[] arr = new int[]{1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20};

        // Average Case Inputs
//        int[] arr = new int[]{3, 1, 5, 2, 4};
//        int[] arr = new int[]{7, 2, 9, 4, 1, 10, 5, 8, 3, 6};
//        int[] arr = new int[]{12, 4, 8, 15, 1, 9, 5, 13, 2, 10, 6, 14, 3, 11, 7};
//        int[] arr = new int[]{15, 2, 18, 5, 9, 12, 1, 16, 8, 20, 3, 14, 7, 10, 19, 4, 11, 17, 6, 13};


        // Worst Case Inputs
//        int[] arr = new int[]{5, 4, 3, 2, 1};
//        int[] arr = new int[]{10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
//        int[] arr = new int[]{15, 14, 13, 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
//        int[] arr = new int[]{20, 19, 18, 17, 16, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
//        for(int i = 0;i<n;i++){
//            arr[i] = sc.nextInt();
//
    }


    //
    // by using swapped flag we can make the optimised bubble sort
    //

    public static int[] bubble(int[] arr, int n){

        int count = 0;

        count++;
        for(int i = 0;i<n-1;i++){
            count++;
            count++;
            boolean swapped = false;
            for(int j = 0;j<n-i-1;j++){
                count++;
                count++;
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    count++;
                    arr[j] = arr[j+1];
                    count++;
                    arr[j+1] = temp;
                    count++;
                    swapped = true;
                }
                count++;

            }
            count++;
            count++;
            if(!swapped){
                break;
            }
        }
        count++;
        System.out.println("Count:" + count);
        return arr;
    }
}
