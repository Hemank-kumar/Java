import java.util.*;


public class Coolection {

//    public static void main(String[] args) {
//        // TODO Auto-generated method stub
//        Queue <Integer> q= new PriorityQueue(Comparator.reverseOrder());
//        q.offer(12);
//        q.offer(89);
//        q.offer(67);
//        q.offer(34);
//        System.out.println(q);
//        System.out.println(q.peek());
//        q.poll();
//        System.out.println(q);
//for (Integer i:q){
//    System.out.println(i);
//}
//    }

//    public static void main(String[] args) {
//        Deque<Integer> q=new ArrayDeque<>();
//        q.offer(12);
//        q.offer(89);
//        q.offer(67);
//        q.offerLast(34);
//        System.out.println(q);
//        System.out.println("peek="+q.peekLast());
//        q.pollLast();
//        System.out.println(q);
//
//        for (Integer i:q){
//    System.out.println(i);
//}
//    }


    public static void main(String[] args) {
//        HashSet<Integer> s = new HashSet<>();
//        s.add(34);
//        s.add(12);
//        s.add(89);
//        s.add(4);
//        s.add(98);
//        System.out.println(s);
//        System.out.println(s.size());
//        System.out.println(s.isEmpty());
//        System.out.println(s);



        Set<Integer> s=new HashSet<>();
        s.add(12);
        s.add(45);
        s.add(23);
        s.add(45);
        s.add(70);
        System.out.println(s);
        s.remove(45);
        System.out.println(s);
    }

}