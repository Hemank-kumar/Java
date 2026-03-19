package AJP.Exercise;

// Write a java program to filter all strings that with the letter 'A' from a list of strings.

import java.util.Arrays;
import java.util.List;

public class ques3 {
    public static void main(String[] args) {
        List<String> ls = Arrays.asList("Hello","Aman","Harsh","Ashutosh","Aman","Tejas");
        ls.stream().filter(x -> x.startsWith("A")).forEach(System.out::println);
    }
}
