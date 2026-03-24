package AJP.Exercise;

import java.util.List;

public class ques32 {
    public static void main(String[] args) {
        List<Integer> ls = List.of(34,32,45,676,983,48);
        ls.stream().map(x->x+10).forEach(System.out::println);
    }
}
