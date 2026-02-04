<<<<<<< HEAD



@FunctionalInterface
interface int1{
    void show();
}

class Demo{
    public static void display() {
        System.out.println("Refrence to static method:");
    }
}

public class methodRefrence {
    public static void main(String[] args) {
        int1 i1 = Demo::display;
        i1.show();
    }
=======
public class methodRefrence {
>>>>>>> master
}
