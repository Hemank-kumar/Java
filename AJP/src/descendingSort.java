//import java.util.*;
//import java.util.Arrays;
//import java.util.Scanner;
//
//public class descendingSort {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        List<Integer> ls = new ArrayList<>();
//        int n = sc.nextInt();
//        for(int i = 0;i<n;i++){
//            ls.add(sc.nextInt());
//        }
//
//        Collections.sort(ls,(a,b) -> b.compareTo(a));
//        System.out.println(ls);
//    }
//}


import java.util.*;

@FunctionalInterface
interface RangeValidator {
    boolean isInRange(int n, int s, int e);
}

class RangeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take inputs
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.print("Enter start of range: ");
        int s = sc.nextInt();

        System.out.print("Enter end of range: ");
        int e = sc.nextInt();

        // Lambda implementation of RangeValidator
        RangeValidator validator = (num, start, end) -> (num > start && num < end);

        // Use the lambda
        if (validator.isInRange(n, s, e)) {
            System.out.println("It is between range");
        } else {
            System.out.println("Not in range");
        }

        sc.close();
    }
}