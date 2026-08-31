import java.util.Scanner;

public class Randomised_QuickSort {

    // 1. Declare the static variable at the class level
    static int count = 0;

    static void quickSort(int[] arr) {
        quickSortLogic(arr, 0, arr.length - 1);
    }

    static void quickSortLogic(int[] arr, int left, int right) {
        count++;
        if (left < right) {
            count++;
            int pi = partition(arr, left, right);

            count++;
            quickSortLogic(arr, left, pi - 1);

            count++;
            quickSortLogic(arr, pi + 1, right);
        }
        count++;
    }

    static int partition(int[] arr, int left, int right) {
        count++;

        int rand = left + (int)(Math.random() * ((right - left) + 1));
        int temp2 = arr[right];
        arr[right] = arr[rand];
        arr[rand] = temp2;
        int pivot = arr[right];

        count++;
        int i = (left - 1);

        count++;
        for (int j = left; j < right; j++) {
            count++;
            count++;
            if (arr[j] <= pivot) {
                count++;
                i++;

                count += 3; // You can combine multiple counts for cleaner code!
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
            count++;
        }
        count++;

        count += 3;
        int temp = arr[i + 1];
        arr[i + 1] = arr[right];
        arr[right] = temp;

        count++;
        return i + 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size: ");
        int size = sc.nextInt();
        int[] arr = new int[size];

        // ================= BEST CASE =================
        for (int i = 0; i < size; i++) {
            arr[i] = i + 1;
        }

        count = 0; // 2. CRITICAL: Reset before use
        quickSort(arr);
        System.out.println("For best case (Sorted Array) Count: " + count);

        // ================= AVERAGE CASE =================
        for (int i = 0; i < size; i++) {
            arr[i] = (int) (Math.random() * 100);
        }

        count = 0; // 2. CRITICAL: Reset before use
        quickSort(arr);
        System.out.println("For average case (Random Array) Count: " + count);

        // ================= WORST CASE =================
        for (int i = 0; i < size; i++) {
            arr[i] = size - i;
        }

        count = 0; // 2. CRITICAL: Reset before use
        quickSort(arr);
        System.out.println("For worst case (Reverse Sorted Array) Count: " + count);

        sc.close();
    }
}