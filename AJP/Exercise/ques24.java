package AJP.Exercise;

import java.util.Arrays;
import java.util.List;

public class ques24 {
    public static void main(String[] args) {
        List<String> ls = Arrays.asList("Himanshu","Harsh","Devansh","Hemank","Ashutosh","Tejas");
        String str = ls.stream().reduce("",(a,b) -> a.length() > b.length() ? a : b);
        System.out.println(str);
    }
}
