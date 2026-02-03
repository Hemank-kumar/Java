//public class noParam {
//    interface noParameter {
//        // Renamed 'dispaly' to 'display' for clarity
//        String display();
//    }
//
//    public static void main(String[] args) {
//        // 1. Lambda implementation
////        noParameter n1 = () -> {
////            return "hello world";
////        };
//
//        noParameter n1 = () -> "hello world";
//
//        // 2. Calling the method and printing
//        String s = n1.display();
//        System.out.println(s);
//    }
//}

import java.util.Scanner;

public class noParam {
    @FunctionalInterface
    interface noParameter {
        // Renamed 'dispaly' to 'display' for clarity
        public int display(int x);
    }

    public static void main(String[] args) {
        // 1. Lambda implementation
//        noParameter n1 = () -> {
//            return "hello world";
//        };

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        noParameter n1 = a ->a*a;

        // 2. Calling the method and printing
        int s = n1.display(n);
        System.out.println("Square of " + n + " is:" + s);
    }
}