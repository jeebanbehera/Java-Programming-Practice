package A05_Inheritance.B02_Multilevel_Inheritance;

public class DemoMain {
    public static void main(String[] args) {
        child c1 = new child();

        c1.grandParents(); // grand parent method access using child class reference variable
        c1.parents(); // parent class method access using child class reference variable
        c1.childs(); // child class method
        
    }
}
