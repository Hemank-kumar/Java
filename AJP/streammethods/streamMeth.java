package AJP.streammethods;

import java.util.List;

public class streamMeth {
    public static void main(String[] args) {
        List<Integer> ls = List.of(30,10,34,65,2,56,10,3,23,33,30);
        ls.stream().distinct().skip(3).forEach(System.out::println);
    }
}
