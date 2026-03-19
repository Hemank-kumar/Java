package AJP.Exercise;

// Write a java program using map() to convert a list of lowercase strings into uppercase thing.

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ques4 {
    public static void main(String[] args) {
        List<String> ls = Arrays.asList("hello","aman","harsh","himanshu","devansh","ashutosh","tejas","shashank");
        System.out.println(ls.stream().map(str -> str.toUpperCase()).collect(Collectors.toList()));
    }
}
