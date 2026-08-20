package AJP.Exercise;

// Find out list of pass and fail students in given list those attendance is more than 60%.

import java.util.List;

public class ques40 {
    public static void main(String[] args) {
        List<Students> ls = List.of(
                new Students(01,"Himanhsu",900,99),
                new Students(02,"Harsh",899,99),
                new Students(03,"Hemank",250,97),
                new Students(04,"Devansh",850,56),
                new Students(05,"Ashutosh",200,78),
                new Students(06,"Tejas",200,58)
        );

        List<Students> eligible = ls.stream().filter(x->x.attendance >=75).toList();
        List<Students> notEligible = ls.stream().filter(x->x.attendance <75).toList();
        List<Students> pass = eligible.stream().filter(x -> x.marks >450).toList();
        List<Students> fail = eligible.stream().filter(x -> x.marks <=450).toList();
        for(Students x : pass){
            System.out.println("Passed students : " + x.name + ", score : " + x.marks);
        }
        for(Students x : fail){
            System.out.println("Failed students : " + x.name + ", score : " + x.marks);
        }
        for(Students x : notEligible){
            System.out.println("Not Eligible students : " + x.name + ", score : " + x.marks);
        }
    }
}
