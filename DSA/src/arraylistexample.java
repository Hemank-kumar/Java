import java.util.*;

public class arraylistexample {
    public static void main(String[] args) {
        ArrayList<String> fruits= new ArrayList<>();
        fruits.add("banana");
        fruits.add("apple");
        fruits.add("mango");
        fruits.add("grapes");
        fruits.add("guava");
        System.out.println(fruits);

        System.out.println(fruits.remove(2));
        System.out.println(fruits);

        fruits.add(2,"litchi");
        System.out.println(fruits);
    }
}
