package AJP.Stream;

import java.util.*;
import java.util.stream.Stream;

class student{
    int salary;
    String name;

    student(int salary , String name){
        this.salary = salary;
        this.name = name;
    }
}

public class streamMap {
    public static void main(String[] args) {
        List<student> l5 = Arrays.asList(
                new student(2000, "Hemank"),
                new student(5000, "Harsh"),
                new student(4500, "Himanshu"),
                new student(4300, "Devansh")
        );

        l5.stream().filter(e -> e.salary>3000).map(e -> e.name).forEach(ele -> System.out.println(ele));

    }
}
