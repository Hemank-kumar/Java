package AJP.streammethods;

import java.util.List;

public class countMeth {
    public static void main(String[] args) {
        List<Integer> ls = List.of(30,10,34,65,2,56,10,3,23,33,30);
        ls.stream().distinct().skip(3).forEach(System.out::println);
        long c2 = ls.stream().skip(1).limit(4).count();
        System.out.println(c2);
        long c1 = ls.stream().count();
        System.out.println(c1);
    }
}
