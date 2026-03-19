package AJP.Exercise;

// From a lisr of numbers,skip first 5 even numbers and print rest.

import java.util.Arrays;
import java.util.List;

public class ques13 {
    public static void main(String[] args) {
        List<Integer> ls = Arrays.asList(2,4,7,3,84,23,7,68,34,56,87,98,23,67,877,98);
        ls.stream().distinct().filter(x->x%2==0).skip(5).forEach(System.out::println);
    }
}
