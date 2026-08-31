import java.util.*;

public class QuickSort {

    static void quickSort(int[] arr, int[] count) {
        quickSortLogic(arr, 0, arr.length - 1, count);
    }

    static void quickSortLogic(int[] arr, int left, int right, int[] count) {
        count[0]++;
        if (left < right) {
            count[0]++;
            int pi = partition(arr, left, right, count);

            count[0]++;
            quickSortLogic(arr, left, pi - 1, count);

            count[0]++;
            quickSortLogic(arr, pi + 1, right, count);
        }
        count[0]++;
    }

    static int partition(int[] arr, int left, int right, int[] count) {
        count[0]++;


        int pivot = arr[right];

        count[0]++;
        int i = (left - 1);
        count[0]++;
        for (int j = left; j < right; j++) {
            count[0]++;

            count[0]++;
            if (arr[j] <= pivot) {
                count[0]++;
                i++;

                count[0]++;
                count[0]++;
                count[0]++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
            count[0]++;
        }
        count[0]++;

        count[0]++;
        count[0]++;
        count[0]++;
        int temp = arr[i + 1];
        arr[i + 1] = arr[right];
        arr[right] = temp;

        count[0]++;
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

        System.out.println("N - " + size);

        System.out.println("For best case:");

        int[] bestCount = new int[1];

        quickSortLogic(arr, 0, size - 1, bestCount);

        System.out.println("Count: " + bestCount[0]);


        // ================= AVERAGE CASE =================
        for (int i = 0; i < size; i++) {
            arr[i] = (int) (Math.random() * 100);
        }

        System.out.println("\nFor average case:");

        int[] averageCount = new int[1];

        quickSortLogic(arr, 0, size - 1, averageCount);

        System.out.println("Count: " + averageCount[0]);


        // ================= WORST CASE =================
        for (int i = 0; i < size; i++) {
            arr[i] = size - i;
        }

        System.out.println("\nFor worst case:");

        int[] worstCount = new int[1];

        quickSortLogic(arr, 0, size - 1, worstCount);

        System.out.println("Count: " + worstCount[0]);

        sc.close();
    }
}