package AJP.Exercise;

import java.util.Arrays;
import java.util.List;

public class ques21 {
    public static void main(String[] args) {
        List<Integer> ls = Arrays.asList(5, 2, 9, 1, 7, 12, 3);
        int ans = ls.stream().filter(num -> num % 2 != 0).reduce(1,(a,b)->a*b);
        System.out.println(ans);
    }
}
