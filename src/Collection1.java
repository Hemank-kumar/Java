import java.util.*;
public class Collection1 {
    public static void main(String[] args){
        ArrayList<Integer> l1=new ArrayList<>();
        l1.add(23);
        l1.add(67);
        l1.add(56);
        l1.add(80);
        System.out.println(l1);
        l1.remove(2);
        System.out.println(l1);
        l1.set(1, 99);
        System.out.println(l1);
        System.out.println(l1.get(1));
        System.out.println(l1.contains(56));
        System.out.println(l1.contains(99));
        System.out.println(l1.indexOf(99));
        System.out.println("size="+l1.size());
        l1.remove(0);
        System.out.println(l1);
        ArrayList<Integer> l2 = new ArrayList<>();
        l2.add(43);
        l2.add(109);
        l1.addAll(l2);
        System.out.println(l1);

        for(int i =0;i<l1.size();i++){
            System.out.println(l1.get(i));
        }
        l1.clear();
        System.out.println(l1.isEmpty());
    }

}