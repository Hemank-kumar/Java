package AJP.Exercise;

import java.util.Arrays;
import java.util.List;

// Given a list of names, remove duplicates and print them in uppercase.
public class ques10 {
    public static void main(String[] args) {
        List<String> ls = Arrays.asList("hello","aman","harsh","himanshu","devansh","ashutosh","tejas","hello","aman","harsh","shashank");
        ls.stream().distinct().map(String::toUpperCase).forEach(System.out::println);
    }
}
