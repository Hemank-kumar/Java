package AJP.Exercise;

import java.util.Arrays;
import java.util.List;

public class ques22 {
    public static void main(String[] args) {
        List<Integer> ls = Arrays.asList(5, 2, 9, 1, 7, 12, 3, -1,-4,-6);
        int sum = ls.stream().map(a -> a > 0 ? a : 0).reduce(0,(a,b)->a+b);
//        int sum = ls.stream().map(a -> a > 0 ? a : 0).reduce(0,(a,b)->a+b);
        System.out.println(sum);
    }
}
