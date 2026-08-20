import java.util.Scanner;

public class searching {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int size = sc.nextInt();

        System.out.print("Enter the target : ");
        int target = sc.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt() ;
        }

        System.out.println("For Linear Search:");
        linearSearch(arr, target);


        System.out.println("For Binary Search:");
        binarySearch(arr, target);
    }

    public static void linearSearch(int[] arr, int target) {
        int count = 0;
        int index = -1;
        count++;
        for (int i = 0; i < arr.length; i++) {
            count++;

            count++;
            if (arr[i] == target) {
                index = arr[i];
                break;

            }
            count++;
        }

        count++;
        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found."); // Note: standard is System.out.println
        }
        System.out.println("Count : " + count);
    }

    public static void binarySearch(int[] arr, int target) {
        int count = 0;
        int low = 0;
        count++;
        int high = arr.length - 1;
        count++;
        int index = -1;

        while (low <= high) {
            count++; // Counts the loop condition check (low <= high)

            int mid = low + (high - low) / 2;
            count++;

            count++; // Counts the equality check
            if (arr[mid] == target) {

                index = mid;
                break;
            } else if (arr[mid] < target) {
                count++; // Counts the < check
                low = mid + 1;
            } else {
                count++;

                high = mid - 1;
            }
        }
        count++;
        count++;
        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found.");
        }
        System.out.println("Count: " + count);
    }
}



