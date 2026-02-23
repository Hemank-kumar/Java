public class concatArray {



    public static void main(String[] args) {
        concatArray ca = new concatArray();
//        int[] arr = {2,4,5,2};
//        int[] result = ca.arrayConcat(arr);
//        System.out.println(result.toString());


        System.out.println(ca.isEven(5));

    }



//    public int[] arrayConcat(int[] nums){
//
//    }



    public String isEven(int num){
//        return (num % 2 == 0) ? "even" : "odd";
        String result = "odd" ;
        if(num %2 == 0) {
            result = "Even";
        }
        return result;
    }
}
