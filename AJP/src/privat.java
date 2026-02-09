
interface inter4{
    private void checkBalance(){
        System.out.println("Khandani Garib saala Balance dekhega");
    }
    default void deposit(){
        System.out.println("Udhaar vapis kar pehle fir jama kariyo");
        checkBalance();
    }
}

public class privat implements inter4 {
    public static void main(String[] args) {
        privat p = new privat();
        p.deposit();
    }
}
