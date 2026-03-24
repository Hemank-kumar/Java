package AJP.Exercise;

import java.util.Arrays;
import java.util.List;

public class ques20 {
    public static void main(String[] args) {
        List<String> ls = Arrays.asList("Himanshu","Harsh","Devansh","Hemank","Ashutosh","Ashutosh");
        String max = ls.stream().filter(st->st.length() > 3).reduce("",(a,b)->a+b);
        System.out.println(max);
    }
}
