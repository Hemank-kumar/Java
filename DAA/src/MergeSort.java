import java.util.*;
public class MergeSort {

    static void mergeSort(int[] arr, int[] count){
        divide(arr, 0, arr.length-1, count);
    }

    static void divide(int[] arr, int left, int right, int[] count){
        if(left < right){
            count[0]++;
            int mid = left + (right - left) / 2;
            count[0]++;
            divide(arr, left, mid, count);
            divide(arr, mid + 1, right, count);
            merge(arr, left, mid, right, count);
        }
        count[0]++;
    }

    static void merge(int[] arr, int left, int mid, int right, int[] count){
        count[0]++;
        int l = mid - left + 1;
        count[0]++;
        int r = right - mid;
        count[0]++;
        int[] lArr = new int[l];

        count[0]++;
        int[] rArr = new int[r];

        count[0]++;
        for(int i = 0; i < l; i++){
            count[0]++;
            count[0]++;
            lArr[i] = arr[left+i];
            count[0]++;
        }

        count[0]++;

        count[0]++;
        for(int i = 0; i < r; i++){
            count[0]++;
            count[0]++;
            rArr[i] = arr[mid+1+i];
            count[0]++;
        }

        count[0]++;

        count[0]++;
        count[0]++;
        count[0]++;
        int i = 0, j = 0, k = left;
        while(i < l && j < r){
            count[0]++;
            if(lArr[i] > rArr[j]){
                count[0]++;
                count[0]++;
                arr[k++] = rArr[j++];
            } else{
                count[0]++;
                count[0]++;
                arr[k++] = lArr[i++];
            }
        }
        count[0]++;
        while(i < l){
            count[0]++;
            count[0]++;
            arr[k++] = lArr[i++];
        }
        count[0]++;
        while(j < r){
            count[0]++;
            count[0]++;
            arr[k++] = rArr[j++];
        }

        count[0]++;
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

            divide(arr, 0, size - 1, bestCount);

            System.out.println("Count: " + bestCount[0]);


            // ================= AVERAGE CASE =================
            for (int i = 0; i < size; i++) {
                arr[i] = (int) (Math.random() * 100);
            }

            System.out.println("For average case:");

            int[] averageCount = new int[1];

            divide(arr, 0, size - 1, averageCount);

            System.out.println("Count: " + averageCount[0]);


            // ================= WORST CASE =================
            for (int i = 0; i < size; i++) {
                arr[i] = size - i;
            }

            System.out.println("For worst case:");

            int[] worstCount = new int[1];

            divide(arr, 0, size - 1, worstCount);

            System.out.println("Count: " + worstCount[0]);

            sc.close();
        }

    }
