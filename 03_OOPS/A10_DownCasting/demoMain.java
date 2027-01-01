package A10_DownCasting;

public class demoMain {
    public static void main(String[] args) {
        parent p1 = new child(); // upcasting
        child c1 = (child) p1; // DownCasting

        c1.details();
        c1.child();
    }
}
