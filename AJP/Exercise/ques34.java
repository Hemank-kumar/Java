package AJP.Exercise;

import java.util.Arrays;
import java.util.List;

public class ques34 {
    public static void main(String[] args) {
        List<String> ls = Arrays.asList("Himanshu","Harsh","Devansh","Hemank","Ashutosh","Tejas");
        ls.stream().map(x->x.substring(0,1)).forEach(System.out::println);
    }
}
