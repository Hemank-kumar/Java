import java.util.Stack;
import java.util.Vector;

public class Collection2 {
    public static void main(String[] args) {
        Vector<String> v= new Vector<>();
        v.add("ram");
        v.add("hola");
        v.add("Sita");
        System.out.println(v);
        System.out.println(v.size());
        System.out.println(v.capacity());
        for (String s:v){
            System.out.println(s);
        }


        Stack<Integer> st = new Stack<>();
        st.push(234);
        st.push(54);
        st.push(980);
        System.out.println(st);
        System.out.println(st.peek());
        st.pop();
        System.out.println(st);
        System.out.println(st.isEmpty());
    }
}
