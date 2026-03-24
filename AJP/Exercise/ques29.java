package AJP.Exercise;

import java.util.List;

public class ques29 {
    public static void main(String[] args) {
        List<Students> ls = List.of(
                new Students(01,"Himanshu"),
                new Students(02,"Harsh"),
                new Students(03,"Devu"),
                new Students(04,"Ashu"),
                new Students(05,"Shanky"),
                new Students(06,"Teju")
        );
        List<Students> l2 = ls.stream().filter(x -> x.name.length() > 5).toList();
        for(Students x : l2){
            System.out.println(x.name);
        }
    }
}
