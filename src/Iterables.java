import java.util.*;

public class Iterables {
    public static void main(String[] args) {

        // ===== Integer List (Forward Iteration + Remove) =====
        List<Integer> L = new ArrayList<>();
        L.add(23);
        L.add(12);
        L.add(45);
        L.add(89);

        System.out.println("Original Integer List: " + L);

        Iterator<Integer> it = L.iterator();
        while (it.hasNext()) {
            Integer i = it.next();   // ✅ only ONE next()
            System.out.println("Reading: " + i);

            if (i == 12) {
                it.remove();        // ✅ safe removal
            }
        }

        System.out.println("After Removal: " + L);

        // ===== String List (Reverse Iteration) =====
        List<String> l2 = new ArrayList<>();
        l2.add("Lion");
        l2.add("Tiger");
        l2.add("Cat");

        System.out.println("\nOriginal String List: " + l2);

        ListIterator<String> li = l2.listIterator(l2.size());

        System.out.println("Reverse Traversal:");
        while (li.hasPrevious()) {
            String s = li.previous();
            System.out.println(s);

            // Modify element safely
            if (s.equalsIgnoreCase("lion")) {
                li.set("Dog");
            }
        }

        System.out.println("After Reverse Modification: " + l2);


        System.out.println("min="+ Collections.min(L));
        System.out.println("max="+ Collections.max(L));
        Collections.sort(L);
        System.out.println(L);
        System.out.println(Collections.frequency(L,67));
    }
}
