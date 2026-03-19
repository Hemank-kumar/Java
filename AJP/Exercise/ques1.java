package AJP.Exercise;

//Write a java program to extract the names of all students from a list of Student objects using map().

import java.util.*;

class Student{
    String name;
    int age;

    Student(String name, int age){
        this.name = name;
        this.age = age;
    }

//    public String getName() {
//        return name;
//    }
}

public class ques1 {
    public static void main(String[] args) {
        List<Student> ls = Arrays.asList(
                new Student("Harsh",22),
                new Student("Himanshu",23),
                new Student("Hemank",24),
                new Student("Devansh",21));
//        ls.stream().map(Student::getName).forEach(System.out::println);
        ls.stream().map(x->x.name).forEach(System.out::println);
    }
}
