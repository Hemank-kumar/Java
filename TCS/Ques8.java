package TCS;

import java.util.Arrays;
import java.util.*;

public class Ques8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        HashMap<String,Integer> map = new LinkedHashMap<>();
        String str = sc.nextLine();

        String[] arr = str.split(" ");
        for(String word : arr){
            if(map.containsKey(word)){
                map.put(word , map.get(word) + 1);
            }else{
                map.put(word , 1);
            }

        }
        String result = "";
        ArrayList<String> list = new ArrayList<>();
        int max = Integer.MIN_VALUE;
        for(Map.Entry<String, Integer> entry : map.entrySet()){
            if(entry.getValue() >= max){
                max = entry.getValue();
                result = entry.getKey();
                list.add(result);
            }
        }
        System.out.println(String.join(", ", list));


    }
}
