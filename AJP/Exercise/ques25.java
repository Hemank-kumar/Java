package AJP.Exercise;

import java.util.List;

public class ques25 {
    public static void main(String[] args) {
        List<Students> ls = List.of(
                new Students(01,"Himanshu"),
                new Students(02,"Harsh"),
                new Students(03,"Devu"),
                new Students(04,"Ashu"),
                new Students(05,"Shanky"),
                new Students(06,"Teju")
        );
        ls.stream().map(name -> name.name).forEach(System.out::println);
    }
}
