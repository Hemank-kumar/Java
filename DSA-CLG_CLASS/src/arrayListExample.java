import java.util.*;

public class arrayListExample {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Mango");
        fruits.add("Apple");
        fruits.add("Grapes");
        fruits.add("Guava");
        fruits.add("Litchi");

        System.out.println(fruits);

        System.out.println(fruits.remove(3));

        fruits.add(2,"Watermelon");
        System.out.println(fruits);
    }
}
