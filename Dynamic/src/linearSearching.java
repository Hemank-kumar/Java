

public class linearSearching {
     public static int linear(int[] arr, int target){
        for(int i = 0; i<arr.length; i++){
            if(arr[i] == target){
//                System.out.println(i);
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int[] arr = {1};
        ;
        int target = 1;
        int ans = linear(arr , target);

        if(ans != -1){
            System.out.println("Element exists at index: " + ans);
        }else{
            System.out.println("Element does not exist");
        }
    }
}
