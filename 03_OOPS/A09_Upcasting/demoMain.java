package A09_Upcasting;

public class demoMain {
    public static void main(String[] args) {

        // Upcasting: Parent reference holds Child object
        parent p1 = new child();


        // Calls the overridden child method
        p1.details();
        
    }
}
