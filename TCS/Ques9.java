package TCS;

import java.util.*;

public class Ques9 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        int[] prices = new int[len];
        for(int i = 0;i<len;i++){
            prices[i] = sc.nextInt();
        }
        if(prices == null || len < 2){
            return ;
        }
        
        int minPrice = Integer.MAX_VALUE;
        int profit = 0;
        for(int i = 0;i<len;i++){
            if(prices[i] < minPrice){
                minPrice = prices[i];
            } else if (prices[i]-minPrice > profit) {
                profit = prices[i]-minPrice;
            }
        }
        System.out.println(profit);
    }
}
