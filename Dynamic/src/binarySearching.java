public class binarySearching {

    static int comp = 0;

    public static int binary(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;
        int mid;


        while(start <= end){
            comp++;
            mid = start + (end - start)/2;
            if(target == arr[mid]) {
                return mid;
            }else if(arr[mid] < target){
                start = mid + 1;
            }else if(arr[mid] > target){
                end = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11};
        int target = 11;
        int ans = binary(arr, target);

        if(ans != -1){
            System.out.println("Element exists at index: " + ans);
        }else{
            System.out.println("Element does not exist");
        }
        System.out.println(comp);
    }
}
