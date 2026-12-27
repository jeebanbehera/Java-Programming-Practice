package A05_Inheritance.A01_Single_Inheritance;

public class DemoMain {
    public static void main(String[] args) {
        child c1 = new child(); // object of the child class
        c1.seyHello(); // Calling the parent class method using the child class reference variable
        c1.seyBuy(); // Calling the child class method using the child class reference variable
    }
}
