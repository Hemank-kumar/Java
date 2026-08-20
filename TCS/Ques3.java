package TCS;

import java.util.Scanner;

public class Ques3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int p = 0;
        for(int i = 0;i<str.length();i++){
            if(str.charAt(i) == 'P'){
                p++;
            }
        }
        System.out.println(p);
    }
}
