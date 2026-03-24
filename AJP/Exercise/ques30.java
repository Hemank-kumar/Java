package AJP.Exercise;

import java.util.List;

public class ques30 {
    public static void main(String[] args) {
        List<Integer> ls = List.of(34,32,45,676,983,48);
        ls.stream().filter(x->x%3==0).forEach(System.out::println);
    }
}
