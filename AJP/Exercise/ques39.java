package AJP.Exercise;

import java.util.Arrays;
import java.util.List;

public class ques39 {
    public static void main(String[] args) {
        List<String> ls = Arrays.asList("Himanshu","Harsh","Devansh","Hemank","Ashutosh","Tejas");
        ls.stream().filter(x->x.length()>5 ).map(x->x.toUpperCase()).forEach(System.out::println);
    }
}
