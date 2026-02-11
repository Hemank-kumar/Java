
sealed class Vehicle permits Bike,Car{
    public void start(){
        System.out.println("Vehicle started");
    }
}

final class Car extends Vehicle{
    public static void run(){
        System.out.println("Car is running");
    }
}

non-sealed class Bike extends Vehicle{
    public void run() {
        System.out.println("Bike is running");
    }
}

class splendor extends Bike{
    public void run(){
        System.out.println("Splendor is running");
    }
}

public class sealedClass {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        v.start();

        Car c = new Car();
        c.run();

        Bike b = new Bike();
        b.run();

        splendor sp = new splendor();
        sp.run();
        sp.start();
    }
}
