////Write a lamda expression to implement the MathOperation functional interface that returns the square of a given integer.
//import java.util.Scanner;
//
//@FunctionalInterface
//interface MathOperation{
//    public int square(int x);
//}
//
//public class lambdaQues {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter the number:");
//        int n = sc.nextInt();
//        System.out.println();
//
//        MathOperation mo = (a) -> a*a;
//
//        System.out.println("Square of number:" + n + " is: " + mo.square(n));
//
//    }
//}



//Write a lambda expression to find the maximum of two numbers

//import java.util.Scanner;
//
//@FunctionalInterface
//interface MathOperation{
//    public int maxNum(int x,int y);
//}
//
//public class lambdaQues {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter the number: ");
//        int n = sc.nextInt();
//        System.out.println();
//        System.out.print("Enter the number: ");
//        int m = sc.nextInt();
//        System.out.println();
//
//        MathOperation mo = (x,y) -> {
//            if(x>y){
//                return x;
//            }else{
//                return y;
//            }
//        };
//
//        System.out.println("Maximum number is: " + mo.maxNum(n,m));
//
//    }
//}


//Use a lambda to join two strings.

import java.util.Scanner;

@FunctionalInterface
interface MathOperation{
    public String joinString(String x, String y);
}

public class lambdaQues {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first string: ");
        String n = sc.nextLine();
//        sc.nextLine();
//        System.out.println();
        System.out.print("Enter the second string: ");
        String m = sc.nextLine();
//        sc.nextLine();
//        System.out.println();

        MathOperation mo = (x,y) -> {
            return x.concat(y);
        };

        System.out.println("Maximum number is: " + mo.joinString(n,m));

    }
}


