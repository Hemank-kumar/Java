package AJP.Exercise;

// From a list of strings, print first 3 strings whose length > 4.

import java.util.Arrays;
import java.util.List;

public class ques12 {
    public static void main(String[] args) {
        List<String> ls = Arrays.asList("hello","aman","harsh","himanshu","devansh","ashutosh","tejas","hello","aman","harsh","shashank");
        ls.stream().filter(ln -> ln.length() > 3).limit(3).forEach(System.out::println);
    }
}
