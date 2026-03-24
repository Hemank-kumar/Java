package AJP.Exercise;

import java.util.*;

public class ques18 {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(5, 2, 9, 1, 7, 12, 3);

        int max = numbers.stream()
                .reduce(Integer.MIN_VALUE,(a, b) -> a > b ? a : b);

        System.out.println(max);
    }
}
