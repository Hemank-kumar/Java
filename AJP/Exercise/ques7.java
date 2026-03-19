package AJP.Exercise;

// Write a java program to filter numbers greater than 20 from a list and multiply each number by 3 using map.

import java.util.Arrays;
import java.util.List;

public class ques7 {
    public static void main(String[] args) {
        List<Integer> ls = Arrays.asList(2,4,7,3,84,23,7,68,34,56,87,98,23,67,877,98);

        ls.stream().filter(num -> num > 20).map(num -> num * 3).forEach(System.out::println);

    }
}
