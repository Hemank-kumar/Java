package DSA.src;

public class twoPointer {
    public static void main(String[] args) {
        int k =3;
        int[] arr = {2,3,4,7,1,9,0};
        int sum = 0;
        for(int i = 0;i<k;i++){
            sum += arr[i];
        }
        int max = sum;

        for(int i = k;i<arr.length;i++){
            sum += arr[i] - arr[i-k];
            if(sum > max){
                max = sum;
            }
        }
        System.out.println(max);
    }
}
