package AJP.Exercise;

import java.util.Arrays;
import java.util.List;

public class ques23 {
    public static void main(String[] args) {
        List<String> ls = Arrays.asList("Himanshu","Harsh","Devansh","Hemank","Ashutosh","Ashutosh");
        String str = ls.stream().reduce("",(a,b) -> a+b);
        System.out.println(str);
    }
}
