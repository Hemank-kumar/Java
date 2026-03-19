package AJP.Exercise;

// Write a java program to filter all strings whose length is greater than 5 from a list of strings.

import java.util.Arrays;
import java.util.List;

public class ques5 {
    public static void main(String[] args) {
        List<String> ls = Arrays.asList("hello","aman","harsh","himanshu","devansh","ashutosh","tejas","shashank");
        ls.stream().filter( str -> str.length() > 5).forEach(System.out::println);
    }
}
