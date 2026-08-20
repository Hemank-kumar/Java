package TCS;

import java.util.Scanner;

public class Ques2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Ques2 q = new Ques2();
        int t = sc.nextInt();
//        sc.nextLine();
        System.out.println();

        int maxCommon = -1;
        int maxIndexCommon = 1;

        for(int i =1;i<=t;i++) {
            String str1 = sc.nextLine();
            String str2 = sc.nextLine();

            String norm1 = q.normalise(str1);
            String nomr2 = q.normalise(str2);

            int[] arr1 = new int[256];
            int[] arr2 = new int[256];

            for(char ch:norm1.toCharArray()){
                arr1[ch]++;
            }
            for(char ch:nomr2.toCharArray()){
                arr2[ch]++;
            }


            int common = 0;
            for(int k = 0; k <256; k++){
                common += Math.min(arr1[k],arr2[k]);
            }

            int len1 = norm1.length();
            int len2 = nomr2.length();

            int minChange = (len1 - common) + (len2 - common);
            String isAnagram = (minChange == 0) ? "Yes" : "No";


            System.out.println("Pair "+i+":");
            System.out.println("Common characters: "+common);
            System.out.println("Anagram status: "+isAnagram);
            System.out.println("Min changes to anagram: "+minChange);
            System.out.println();

            if(common > maxCommon){
                maxCommon = common;
                maxIndexCommon = i;
            }
        }
        System.out.println("Most similar pair: " + maxIndexCommon);

    }

    public String normalise(String str){
        StringBuilder sb = new StringBuilder();
        for(char ch : str.toCharArray()){
            if(Character.isLetterOrDigit(ch)){
                sb.append(Character.toLowerCase(ch));
            }
        }
        return sb.toString();
     }

}
