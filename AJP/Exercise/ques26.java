package AJP.Exercise;

import java.util.List;

public class ques26 {
    public static void main(String[] args) {
        List<Integer> l1 = List.of(34,32,45,676,983,45);
        List<Integer> l2 = l1.stream().filter(x -> x > 50).toList();
        System.out.println(l2);
        for(int x : l2){
            System.out.println(x);
        }
    }
}
