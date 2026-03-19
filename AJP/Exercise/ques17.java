package AJP.Exercise;

// Count total elements using reduce() (without using count()).

import java.util.Arrays;
import java.util.List;

public class ques17 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5);

        int count =
                list.stream()
                        .reduce(0, (c, e) -> c + 1, Integer::sum);

        System.out.println(count);
    }
}
