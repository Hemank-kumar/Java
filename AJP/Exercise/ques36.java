package AJP.Exercise;

import java.util.List;

public class ques36 {
    public static void main(String[] args) {
        List<Integer> ls = List.of(34,32,45,676,983,48);

        //   Number into its Square
        ls.stream().map(x->x*x).forEach(System.out::println);

        //   Number into its Double
        List<Integer> l1 = ls.stream().map(x -> 2*x).toList();
        System.out.println("Doubled : "+ l1);
    }
}
