package AJP.Stream;
import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class streamAPI {
    public static void main(String[] args){
        //way 1
        int[] arr = {3,4,7,89,43,80};
        IntStream s = Arrays.stream(arr);
        s.forEach(x->System.out.println(x));

        //way 2 values
        Stream<Integer> s2 = Stream.of(2,6,45,34);
        s2.forEach(x->System.out.println(x));

        //way 3 collection
        List<Integer> l3 = new ArrayList<>();
        l3.add(45);
        l3.add(89);
        l3.add(23);
        l3.add(70);

        Stream<Integer> s3 = l3.stream();
        s3.forEach(x->System.out.println(x));
    }
}

