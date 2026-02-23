
abstract  class Shape{
    abstract public void calculate(int x, int y);
}

class Rectangle extends Shape{
    public void calculate(int l,int b){
        int area = l * b;
        System.out.println("area: " + area);
    }
}

public class abs {
    public static void main(String[] args) {
        Rectangle rc = new Rectangle();
        rc.calculate(2,3);
    }
}
