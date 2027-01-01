package A15_Default_Static;

public class DriverMain {
    public static void main(String[] args) {
        car c1 = new BMW();
        c1.move();
        c1.saftey();
        c1.gps();


        car c2 = new Audi();
        c2.move();
        c2.saftey();
        c2.gps();

        car.m1(); // Static method call
    }
}
