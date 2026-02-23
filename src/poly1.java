import java.util.HashMap;

public class poly1 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("apple",20);
        map.put("mango",30);
        map.put("maf",10);
        map.put("equerry",80);
        map.put("xvcb",90);
        map.put("aswg",78);
        System.out.println(map);
        System.out.println(map.containsKey("apple"));
    }
}
