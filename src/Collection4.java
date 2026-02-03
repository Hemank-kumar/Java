import java.util.*;

public class Collection4 {
    public static void main(String[] args) {
        Map<Integer,String> m = new HashMap<>();
        m.put(2,"ram");
        m.put(1,"sita");
        m.put(4,"tia");
        m.put(3,"rohit");
        System.out.println(m);
        m.put(null,"shyam");
        m.put(5,null);
        System.out.println(m);
        m.remove(1);
        System.out.println(m);

        for(Map.Entry<Integer,String> e:m.entrySet()){
            System.out.println(e.getValue());
            System.out.println(e.getKey());
        }
        System.out.println(m.size());

        Hashtable<Integer,String> ht = new Hashtable<>();
        ht.put(1,"xyz");
        ht.put(2,"green");
        ht.put(3,"abc");
        ht.put(4,null);
        System.out.println(ht);
    }
}
