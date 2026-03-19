package AJP.Exercise;

// Find the maximum number using reduce().

import java.util.Arrays;
import java.util.List;

public class ques16 {
    public static void main(String[] args) {
        List<Integer> ls = Arrays.asList(2,4,7,3,84,23,7,68);
        System.out.println(ls.stream().reduce(Integer.MIN_VALUE, Integer::max));
    }
}
