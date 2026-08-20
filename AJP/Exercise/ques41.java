package AJP.Exercise;

// Write a java program to count how many numbers in a list are greater than 50 using filter() and count().

import java.util.List;

public class ques41 {
    public static void main(String[] args) {
        List<Integer> ls = List.of(34,32,45,676,983,48);
        System.out.println("No. of Elements : "+ls.stream().filter(x -> x > 50).count());
    }
}
