package TCS;

import java.util.Scanner;

public class Ques1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int id = sc.nextInt();
        int basic_sal = sc.nextInt();
        int exp = sc.nextInt();
        int rating = sc.nextInt();
        int atte = sc.nextInt();
        int over = sc.nextInt();
        int warning = sc.nextInt();

        String status = "";
        if(atte < 70){
            status = "Terminated";
        } else if (warning >= 3) {
            status = "Under Review";
        }else{
            status = "Active";
        }

        String grade = switch (rating){
            case 5 -> "A";
            case 4 -> "B";
            case 3 -> "C";
            case 2 -> "D";
            case 1 -> "E";
            default -> "";
        };

        int bonus = 0;
        if(status.equals("Active")){
            int gradeBonus = 0;
            if(grade == "A"){
                gradeBonus = (int)(0.30*basic_sal);
            }else if(grade == "B"){
                gradeBonus = (int)(0.20*basic_sal);
            }else if(grade == "C"){
                gradeBonus = (int)(0.10*basic_sal);
            }else{
                gradeBonus = (int)(0*basic_sal);
            }

            int exp_bonus = 0;
            if(exp > 10){
                exp_bonus = (int)(0.10*basic_sal);
            }else if(exp > 5){
                exp_bonus = (int)(0.05*basic_sal);
            }else{
                exp_bonus = (int)(0*basic_sal);
            }

            int over_bonus = 0;
            if(over > 50){
                over_bonus = 200*over;
            }
            else if(over > 50){
                over_bonus = 100*over;
            }else{
                over_bonus = 0*over;
            }

            bonus = gradeBonus + exp_bonus + over_bonus;

        }

        int finalSal = basic_sal + bonus;

        System.out.println("EmployeeID " + id);
        System.out.println("PerformanceGrade " + grade);
        System.out.println("BonusAmount "+bonus);
        System.out.println("FinalSalary "+finalSal);
        System.out.println("EmploymentStatus " + status);

    }
}
