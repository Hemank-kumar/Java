package TCS;

import java.util.ArrayList;
import java.util.Scanner;




// ======================================

// isme TLE hai

// =======================================
public class Ques5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();
        while(sc.hasNext()){
            arr.add(sc.nextInt());
        }
        int total = 0;
        for(int num : arr){
           total += num;
        }
        System.out.println(total);
    }
}
