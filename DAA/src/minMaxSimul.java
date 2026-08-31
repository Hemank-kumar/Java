import java.util.Arrays;
import java.util.Scanner;

public class minMaxSimul {

    static void minMax(int[] arr,int size){
        int max ;
        int min ;
        if (arr[0] < arr[1]) {
            min = arr[0];
            max = arr[1];
        } else {
            min = arr[1];
            max = arr[0];
        }
        for(int i = 2;i<size-1;i+=2){
            if(arr[i] < arr[i+1]){
//                if(i == 0){
//                    min = arr[i];
//                    max = arr[i+1];
//                }
               if(arr[i] < min){
                    min = arr[i];

                }
                if(arr[i+1] > max) max = arr[i+1];
            }else{
//                if(i == 0){
//                    max = arr[i];
//                    min = arr[i+1];
//                }
                if(arr[i+1] < min) {
                    min = arr[i + 1];

                }
                if(arr[i] > max) max = arr[i];
            }
        }
        System.out.println("min: "+min);
        System.out.println("max: "+max);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i < size; i++){
            arr[i] = i+1;
        }
        System.out.println("N - " + size);
        System.out.println("For best case: ");
        System.out.println(Arrays.toString(arr));
        minMax(arr, size);

        for(int i = 0; i < size; i++){
            arr[i] = (int) (Math.random()*100);
        }

        System.out.println("For average case: ");
        System.out.println(Arrays.toString(arr));
        minMax(arr, size);


        for(int i = 0; i < size; i++){
            arr[i] = size-i;
        }

        System.out.println("For worst case: ");

        System.out.println(Arrays.toString(arr));
        minMax(arr, size);
    }

}
