package AJP.Exercise;

import java.util.List;

public class ques27 {
    public static void main(String[] args) {

        List<Students> ls = List.of(
                new Students(01,"Himanshu"),
                new Students(02,"Harsh"),
                new Students(03,"Devu"),
                new Students(04,"Ashu"),
                new Students(05,"Shanky"),
                new Students(06,"Teju")
        );
        ls.stream().filter(x->x.name.startsWith("A")).forEach(x -> System.out.println(x.name));
        ls.stream().filter(x->x.name.endsWith("u")).forEach(x -> System.out.println(x.name));
    }
}
