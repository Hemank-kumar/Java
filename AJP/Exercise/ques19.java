package AJP.Exercise;

import java.util.Arrays;
import java.util.List;

public class ques19 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 2, 9, 1, 7, 12, 3);
        int max = numbers.stream().reduce(0,(a,b)->a+1);
        System.out.println(max);
    }
}
