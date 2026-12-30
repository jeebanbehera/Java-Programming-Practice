package A08_Polymorphism.B02_Run_time_polymorphism;

public class demo {
    public static void main(String[] args) {
        // Performing upcasting (Parent reference = Child object)
        Employee1 e1 = new Employee2();


        // Calling the overridden method
        // Method execution is decided at runtime
        e1.saftey();
    }
}
