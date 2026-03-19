package AJP.Exercise;

// Write a java program to filter employees whose salary is greater than 60,000 and return their names in uppercase using map().

import java.util.Arrays;
import java.util.List;

class Employees{
    int salary;
    String name;
    Employees(String name, int salary){
        this.name = name;
        this.salary = salary;
    }
}

public class ques9 {
    public static void main(String[] args) {
        List<Employees> ls = Arrays.asList(
                new Employees("harsh",80000),
                new Employees("himanshu",75000),
                new Employees("devansh",59000),
                new Employees("hemank",18000),
                new Employees("ashu",61000),
                new Employees("tejas",55000)
        );
        ls.stream().filter(emp -> emp.salary > 60000).map(emp -> emp.name).forEach(System.out::println);
    }
}
