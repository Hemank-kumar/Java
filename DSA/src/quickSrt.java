package DSA.src;

public class quickSrt {
    public static void main() {
        int[] arr = {5,4,3,6,8,72,1};
        quick(arr,0,arr.length-1);
    }
    public static void quick(int[] arr,int l,int h){
        if(l<h){
            int pi = partition(arr,l,h);
            quick(arr,l,pi-1);
            quick(arr,pi+1,h);
        }
    }
    public static int partition(int[] arr, int l,int h){
        int pivot = arr[h];
        int i = l - 1;
        for(int j = l;j<h;j++){
            if(arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i+1];
        arr[i+1] =arr[h];
        arr[h] = temp;
        return i + 1;
    }
}
