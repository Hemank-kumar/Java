package AJP.Stream;

import java.util.*;
import java.util.stream.Stream;


class Employee{
    String name;
    int salary;

    Employee(int salary, String name){
        this.salary = salary;
        this.name = name;
    }
}

public class streamMap2 {
    public static void main(String[] args) {
        List<Employee> l6 = Arrays.asList(
                new Employee(20000, "A"),
                new Employee(100000, "B"),
                new Employee(50000, "C"),
                new Employee(70000, "D"),
                new Employee(38000, "E")
        );

        l6.stream().filter(x -> x.salary>60000).map(e -> e.name).forEach(name -> System.out.println(name));
    }
}
