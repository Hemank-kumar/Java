package AJP.Stream;

import java.util.Arrays;
import java.util.List;

class Name{
    String name;
    Name(String name){
        this.name = name;
    }
}

public class streamMap3 {
    public static void main(String[] args) {
        List<Name> l7 = Arrays.asList(
                new Name("Hemank"),
                new Name("Harsh"),
                new Name("Himanshu"),
                new Name("Devansh"),
                new Name("Hemant"),
                new Name("Ayushman"),
                new Name("Ashutosh"),
                new Name("Tejas"),
                new Name("Shashank")
        );
        l7.stream().filter(name -> name.name.length()>7).map(n->n.name).forEach(n-> System.out.println(n));
    }
}
