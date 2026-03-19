package AJP.Exercise;

// Write a java program to filter numbers divisible by 3 from a list of integers.

import java.util.Arrays;
import java.util.List;

public class ques6 {
    public static void main(String[] args) {
        List<Integer> ls = Arrays.asList(2,4,7,3,84,23,7,68,34,56,87,98,23,67,877,98);
        ls.stream().filter(num -> num%3==0).forEach(System.out::println);
    }
}
