//  Create a class Greeter and call sayHello(String name) via method reference

//@FunctionalInterface
//interface Greet{
//    public void greet(String name);
//}
//
//class demo{
//    public static void display(String name){
//        System.out.println("Greet " + name);
//    }
//}
//
//public class methRefrence {
//    public static void main(String[] args) {
//        Greet gt = demo::display;
//        gt.greet("Hemank");
//    }
//}


//  Create a functional interface that takes a String and returns its length. Then, use the method reference String::length to implement this interface.

//import java.util.*;
//
//@FunctionalInterface
//interface StrLength{
//    int stringLength(String str);
//}
//
//class demo1{
//    public static int display(String str){
//        return str.length();
//    }
//}
//
//class methRefrence{
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter a Text: ");
//        String str = sc.nextLine();
//        StrLength sl = demo1::display;
//        int slength = sl.stringLength(str);
//        System.out.println("Length : " + slength);
//    }
//}



//  Write a method reference to check if a string is empty using String class

//import java.util.Scanner;
//
//@FunctionalInterface
//interface EmptyCheck{
//    boolean check(String str);
//}
//
//class methRefrence{
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter the text: ");
//        String str = sc.nextLine();
//
//        EmptyCheck ec = String::isEmpty;
//        System.out.println((ec.check(str)) ? "True" : "False");
//
//    }
//}


//  Constructor reference for a class Book

import java.util.Scanner;

class Book{
    String title;

    Book(String title){
        this.title = title;
        System.out.println("Book created: " + title);
    }
}

@FunctionalInterface
interface BookFactory{
    Book create(String title);
}

class methRefrence{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the text: ");
        String str = sc.nextLine();

        BookFactory bf = Book::new;
        Book book = bf.create(str);
    }
}