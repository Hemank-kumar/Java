import java.util.Scanner;

public class switchExp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String month = sc.next();
        String season = switch(month){
            case "nov","dec","jan","feb" -> {
                System.out.println("greetings of the day");
                yield "winter";
            }case "jun", "jul" ->{
                System.out.println("greeting of the day");
                yield "summer";
            }
            default ->{
                yield "invalid month";
            }
        };

        System.out.println("Season is: " + season);
    }
}
