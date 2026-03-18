package DSA.src;
//
//import java.util.Scanner;
//
//public class towerOfHanoi {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        recTower(n,'A','B','C');
//    }
//    public static void recTower(int num, char source, char auxilary, char destination){
//        if(num == 1){
//            System.out.println("Disc"+num+" transfered from"+source+"to"+destination);
//            return;
//        }else{
//            recTower(num-1,source,destination,auxilary);
//            System.out.println("Disc"+num+" transfered from"+source+"to"+destination);
//            recTower(num-1,auxilary,source,destination);
//        }
//    }
//}



import java.sql.SQLOutput;
import java.util.*;

public class towerOfHanoi{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        recTower(n,'A','B','C');
    }
    public static void recTower(int num,char source, char auxilary, char destination){
        if (num == 1) {
            System.out.println("Disc"+num+" transfered from "+source +" to "+destination);
            return;
        }else{
            recTower(num-1,source,destination,auxilary);
            System.out.println("Disc"+num+" transfered from "+source +" to "+destination);
            recTower(num-1,auxilary,source,destination);
        }
    }
}