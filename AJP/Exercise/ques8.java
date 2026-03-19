package AJP.Exercise;

// Write a java a program to filter strings whose length is greater than 4 and convert them to uppercase using map().

import java.util.Arrays;
import java.util.List;

public class ques8 {
    public static void main(String[] args) {
        List<String> ls = Arrays.asList("hello","aman","harsh","himanshu","devansh","ashutosh","tejas","shashank");
        ls.stream().filter( str -> str.length() > 5).map(str -> str.toUpperCase()).forEach(System.out::println);
    }
}
