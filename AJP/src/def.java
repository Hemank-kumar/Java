
interface inter1 {
    default void def1() {
        System.out.println("Default method inside interface 1");
    }
}
interface inter2{
    default void def1(){
        System.out.println("Default method inside interface 2");
    }
}

interface inter3{
    static int add(int x, int y){
        return x+y;
    }
}

public class def implements inter1, inter2{
    public void def1(){
        inter1.super.def1();
        inter2.super.def1();
    }
    public static void main(String[] args) {
        def d = new def();
        d.def1();
        System.out.println(inter3.add(4,3));
    }
}
