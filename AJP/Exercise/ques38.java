package AJP.Exercise;

import java.util.List;

public class ques38 {
    public static void main(String[] args) {
        List<Integer> ls = List.of(34,32,45,676,983,48,-2,-6,-34);
        ls.stream().filter(x->x>20).map(x->x*2).forEach(System.out::println);
    }
}
