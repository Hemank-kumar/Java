import java.util.Arrays;
import java.util.Scanner;

public class selectionSort {

    // Helper class to return both the sorted array and the step count
    static class SortResult {
        int[] sortedArray;
        int count;

        SortResult(int[] sortedArray, int count) {
            this.sortedArray = sortedArray;
            this.count = count;
        }
    }


    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size (5, 10, 15, or 20): ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            return;
        }

        int size = sc.nextInt();
        int[][] arrays = getArrays(size);
//        int[] arr = new int[n];
//        for(int i = 0;i<n;i++){
//            arr[i] = sc.nextInt();
//        }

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

        if (arrays == null) {
            System.out.println("Hardcoded data for size " + size + " is not available.");
            return;
        }

        // We use .clone() so the sorting doesn't alter the original hardcoded arrays
        SortResult bestResult = selection(arrays[0].clone());
        SortResult avgResult = selection(arrays[1].clone());
        SortResult worstResult = selection(arrays[2].clone());

        // Print Tabular Output
        System.out.println("\n-------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-15s | %-12s | %-70s%n", "Case Type", "Step Count", "Sorted Array");
        System.out.println("-------------------------------------------------------------------------------------------------------------");

        System.out.printf("%-15s | %-12d | %-70s%n", "Best Case", bestResult.count, Arrays.toString(bestResult.sortedArray));
        System.out.printf("%-15s | %-12d | %-70s%n", "Average Case", avgResult.count, Arrays.toString(avgResult.sortedArray));
        System.out.printf("%-15s | %-12d | %-70s%n", "Worst Case", worstResult.count, Arrays.toString(worstResult.sortedArray));

        System.out.println("-------------------------------------------------------------------------------------------------------------");

    }

    public static SortResult selection(int[] arr){

        int n = arr.length;
        int count = 0;

        count++; // Initialization of outer loop (int i = 0)
        // Changed to n-1: The last element is inherently sorted once the rest are.
        for(int i = 0; i < n - 1; i++){
            count++; // Outer loop condition check (i < n - 1)
            count++; // Outer loop increment step (i++)

            int minIndex = i;
            count++; // minIndex assignment

            count++; // Initialization of inner loop (int j = i + 1)
            for(int j = i + 1; j < n; j++){
                count++; // Inner loop condition check (j < n)
                count++; // Inner loop increment step (j++)

                count++; // if condition comparison (arr[j] < arr[minIndex])
                if(arr[j] < arr[minIndex]){
                    minIndex = j;
                    count++; // minIndex reassignment
                }
            }
            count++; // Inner loop final failing condition check

            // Unconditional Swap (Non-optimized: swaps even if minIndex == i)
            int temp = arr[minIndex];
            count++;
            arr[minIndex] = arr[i];
            count++;
            arr[i] = temp;
            count++;
        }
        count++; // Outer loop final failing condition check

        return new SortResult(arr, count);
    }



    public static int[][] getArrays(int size){
        switch (size){
            case 5:
                return new int[][]{
                        {1, 2, 3, 4, 5},
                        {3, 1, 5, 2, 4},
                        {5, 4, 3, 2, 1}
                };
            case 10:
                return new int[][]{
                        {1, 2, 3, 4, 5, 6, 7, 8, 9, 10},
                        {7, 2, 9, 4, 1, 10, 5, 8, 3, 6},
                        {10, 9, 8, 7, 6, 5, 4, 3, 2, 1}
                };
            case 15:
                return new int[][]{
                        {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15},
                        {12, 4, 8, 15, 1, 9, 5, 13, 2, 10, 6, 14, 3, 11, 7},
                        {15, 14, 13, 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1}
                };
            case 20:
                return new int[][]{
                        {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20},
                        {15, 2, 18, 5, 9, 12, 1, 16, 8, 20, 3, 14, 7, 10, 19, 4, 11, 17, 6, 13},
                        {20, 19, 18, 17, 16, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1}
                };
            default:
                return null;
        }
    }
}
