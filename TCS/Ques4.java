package TCS;

import java.util.Scanner;

public class Ques4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int days = sc.nextInt();
        int fine = 0;
        if (days > 10){
            fine += (days-10)*10;
            days = 10;
        }
        if(days > 5){
            fine += (days - 5) * 5;
            days = 5;
        }
        fine += days*2;
        System.out.println(fine);
    }
}