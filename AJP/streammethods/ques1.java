package AJP.streammethods;

import java.util.List;

public class ques1 {
    public static void main(String[] args) {
        List<Integer> ls = List.of(30,10,35,65,2,56,10,3,23,33,30);
        ls.stream().filter(x->x%2==0).limit(3).forEach(System.out::println);
    }
}
