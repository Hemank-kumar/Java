import java.util.*;

public class switchStat {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String c1=sc.next();
        char c=c1.charAt(0);
        int num1=sc.nextInt();
        int num2=sc.nextInt();

        //Switch Expression
        int result = switch(c){
            case '+'->(num1+num2);
            case '-'->(num1-num2);
            case '*'->(num1*num2);
            case '/'->(num1/num2);
            default->-1;
        };
        System.out.println(result);

    String day = "Monday";
    int d= switch (day) {
        case "Monday","Friday","Sunday"->6;
        case "Tuesday"->7;
        case "Wednesday"->8;
        case "Thursday","Saturday"->9;
        default -> -1;
    };
    System.out.println(d);
}
}