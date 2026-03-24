package AJP.Exercise;

import java.util.List;

public class ques35 {
    public static void main(String[] args) {
        List<Integer> ls = List.of(34,32,45,676,983,48,-2,-6,-34);
        ls.stream().map(x->x>0 ? x : 0).forEach(System.out::println);
    }
}
