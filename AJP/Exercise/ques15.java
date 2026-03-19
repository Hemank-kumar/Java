package AJP.Exercise;

// Find product of elements in a list.

import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;

public class ques15 {
    public static void main(String[] args) {
        List<Integer> ls = Arrays.asList(2,4,7,3,84,23,7,68);
        BigInteger product = BigInteger.valueOf(ls.stream().reduce(1,(a, b)->a*b));
        System.out.println(product);
    }
}
