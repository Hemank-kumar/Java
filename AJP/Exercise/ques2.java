package AJP.Exercise;

//Write the program to filter numbers greater than 50 from a list of integers and store them in a new list.

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ques2 {
    public static void main(String[] args) {
        List<Integer> ls = Arrays.asList(23,43,64,75,32,98,234,45,23,45,561,23,54);

        List<Integer> result = ls.stream().filter(num->num > 50).collect(Collectors.toList());
        System.out.println(result);

    }
}
