import java.util.Scanner;

// Works only on Integer

@FunctionalInterface
interface Calculator{
    int calculate(int a,int b);
}

public class lambdaCalci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number:");
        int x =sc.nextInt();
        System.out.println();
        System.out.print("Enter Second number:");
        int y = sc.nextInt();
        System.out.println();

        Calculator add = (a, b) -> a+b;
        Calculator sub = (a, b) -> a-b;
        Calculator mult = (a, b) -> a*b;
        Calculator div = (a, b) -> a/b;

        System.out.println("Addition:" + add.calculate(x,y));
        System.out.println("Subtraction:" + sub.calculate(x,y));
        System.out.println("Multiplication:" + mult.calculate(x,y));
        System.out.println("Division:" + div.calculate(x,y));
    }
}
