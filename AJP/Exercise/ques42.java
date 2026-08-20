package AJP.Exercise;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

// Write a java program to remove the duplicate elements from the list , sort them in descending order using sorted(Comparator), and display the result.

public class ques42 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10,20,10,30,40,30,50);

        list.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);
    }
}
