package A15_Default_Static;

public class BMW implements car {
    public void move(){
        System.out.println("Speed Engine");
    }
    @Override
    public void saftey(){
        System.out.println("5* Rating");
    }
    public void gps(){
        System.out.println("ISRO gps");
    }
}
