package AJP.streammethods;

import java.util.Comparator;
import java.util.List;

public class sortedMeth {
    public static void main(String[] args) {
        List<Integer> l1 = List.of(34,32,45,676,983,45);
        List<Integer> l2 = l1.stream().sorted(Comparator.reverseOrder()).toList();

//   Sort in reverse order
//      List<Integer> l2 = l1.stream().sorted((x,y)->y.compareTo(y)).toList();
        System.out.println(l2);

        // Find min
        int minimum = l1.stream().min((x,y) -> x.compareTo(y)).get();
        System.out.println(l1);
        System.out.println(minimum);


        // Find max
        int maximum = l1.stream().max((x,y) -> x.compareTo(y)).get();
        System.out.println(maximum);
    }
}
