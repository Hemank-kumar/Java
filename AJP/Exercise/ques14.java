package AJP.Exercise;

// Count number of strings starting with 'A'.

import java.util.Arrays;
import java.util.List;

public class ques14 {
    public static void main(String[] args) {
        List<String> ls = Arrays.asList("hello","aman","harsh","himanshu","devansh","ashutosh","tejas","hello","aman","harsh","shashank");
        System.out.println(ls.stream().filter(ln -> ln.toUpperCase().startsWith("A")).count());
    }
}
