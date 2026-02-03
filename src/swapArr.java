import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;


public class swapArr {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        System.out.println(Arrays.toString(arr));
        reverse(arr);
//        swap(arr , 3 ,5);
//        max(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void swap(int[] arr,int index1 ,int index2){
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }

    public static int[] reverse(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while(start < end){
            swap(arr , start , end);
            start++;
            end--;
        }
        return arr;
    }
//
//    public static void max(int[] arr){
//        int max = Integer.MIN_VALUE;
//        for(int i : arr){
//            if(max < arr[i]){
//                max = arr[i];
//            }
//        }
//        System.out.println(max);
//    }
}

