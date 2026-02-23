//
//class A{
//    int x =34;
//    A(String str){
//        System.out.println(str);
//    }
//}
//
//class B extends A{
//    int y = 67;
//    B(){
//        super("Hello");
//        System.out.println("Inside the child constructor");
//    }
//    void display(){
//        System.out.println(super.x);
//        System.out.println("class B");
//    }
//}
//
//public class inheritance {
//    public static void main(String[] args) {
//        B b = new B();
//        b.display();
//    }
//}


//class Vehicle1{
//    int speed = 40;
//    Vehicle1(String str){
//        System.out.print(str);
//        System.out.println(this.speed);
//    }
//}
//public class inheritance{
//    public static void main(String[] args) {
//        Vehicle1 vh = new Vehicle1("Speed of vehicle : ");
//    }
//}

class Book1{
    String title;
    double price;

    Book1(){
        this("Unknown book",234.4);
        System.out.println("default constructor called");
    }
    Book1(String title){
        this(title,346.6);
        System.out.println("Single parameterised constructor called");
    }

    Book1(String title, double price){
        this.title = title;
        this.price = price;
        System.out.println("Double parameterised constructor called");
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
        System.out.println("-------------------");
    }

        }

public class inheritance{
    public static void main(String[] args) {
        Book1 b1 = new Book1();
        Book1 b2 = new Book1("CNT");
        Book1 b3 = new Book1("DBMS",685.4);


        b1.display();
        b2.display();
        b3.display();
    }
}