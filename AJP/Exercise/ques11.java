package AJP.Exercise;

// Print first 5 elements from a list of integers.

import java.util.Arrays;
import java.util.List;

public class ques11 {
    public static void main(String[] args) {
        List<Integer> ls = Arrays.asList(2,4,7,3,84,23,7,68,34,56,87,98,23,67,877,98);
        ls.stream().limit(5).forEach(System.out::println);
    }
}
