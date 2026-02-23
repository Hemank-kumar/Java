//public class arrayDiagonalIndex {
//    public static void main(String[] args) {
//        int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
//
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[i].length; j++) {
//                if((i+j) == 2){
//                    for(int k=0;k<=i;k++){
//                        System.out.print(" ");
//                    }
//                    System.out.print(arr[i][j] + " ");
//                }
//            }
//            System.out.println();
//        }
//    }
//}

import java.util.HashSet;
import java.util.Set;

public class arrayDiagonalIndex{
    public static void main(String[] args) {
        Set <Integer> st = new HashSet<>();
        st.add(20);
        st.add(20);
        st.add(30);
        st.add(40);
        st.add(30);
        st.add(60);
        System.out.println(st);
        st.contains(20);
        System.out.println(st.contains(20));
    }
}