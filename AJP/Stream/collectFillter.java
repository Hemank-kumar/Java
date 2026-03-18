package AJP.Stream;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class collectFillter {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        List<Integer> l3 = new ArrayList<>();
        l3.add(45);
        l3.add(89);
        l3.add(23);
        l3.add(70);

//        Stream<Integer> s3 = l3.stream();
//		s3.forEach(x ->{
//			if(x%2 == 0) {
//				list.add(x);
//			}
//		});
//		System.out.println(list);
//        List<Integer>l4 = s3.filter(x->x%2==0).collect(Collectors.toList());
//        System.out.println(l4);

//        s3.filter(x->x%2==0).forEach(a -> System.out.println(a));


        //remove the s3 from '//'

//        without intialising l3
//        List<Integer>l4 = l3.stream().filter(x->x%2==0).collect(Collectors.toList());
//        System.out.println(l4);


        Stream<Integer> s3 = l3.stream();
        List<Integer>l4 = l3.stream().filter(x->x%2==0).map(x -> x*x).collect(Collectors.toList());
        System.out.println(l4);

    }
}
