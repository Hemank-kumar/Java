public class LinearSorting {
    public static void main(String[] args) {
        int[] arr = {1, 55, 89, 56, 978, 345, 87, 23, 9, 79, 76, 89};
        int target = 978;
        System.out.println(linearSearch(arr, target));
    }
    static int linearSearch(int[] arr, int target){
        if(arr.length == 0) {
            return -1;
        }

        for(int i =0 ; i<arr.length; i++){
            if(target == arr[i]){
                System.out.println(i);
                return arr[i];
            }
        }
        return -1;
    }
}