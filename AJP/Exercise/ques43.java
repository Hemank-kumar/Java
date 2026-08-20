package AJP.Exercise;

import java.util.Arrays;
import java.util.List;

//Write a java program to filter all stringd starting with letter 'A' sort them, and display only the first 3 elemnts+

public class ques43 {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Aman","Ravi","Ankit","Ajay","Arjun");

        list.stream()
                .filter(x -> x.startsWith("A"))
                .sorted()
                .limit(3)
                .forEach(System.out::println);
    }
}
