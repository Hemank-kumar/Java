package AJP.Exercise;

import java.util.List;

public class ques37 {
    public static void main(String[] args) {
        List<Students> ls = List.of(
                new Students(01,"Himanshu",50000),
                new Students(02,"Harsh",32000),
                new Students(03,"Devu",560000),
                new Students(04,"Ashu",54000),
                new Students(05,"Shanky",78900),
                new Students(06,"Teju",34000)
        );
        ls.stream().filter(x->x.salary > 60000).map(x->x.name.toUpperCase()).forEach(System.out::println);
    }
}
