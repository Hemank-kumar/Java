import java.util.ArrayList;
import java.util.List;

public class foreEachmeth {
    public static void main(String[] args) {
        List<Integer> ls = new ArrayList<>();
        ls.add(22);
        ls.add(32);
        ls.add(54);
        ls.add(67);
        ls.add(87);
        ls.add(21);

        ls.forEach( i  -> {
            if(i % 2 == 0){
                System.out.println(i);
            }
        });
    }
}
