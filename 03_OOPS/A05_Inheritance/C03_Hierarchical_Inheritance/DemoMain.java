public class DemoMain {
    public static void main(String[] args) {
        child1 c1 = new child1(); // Creating an object of the child1 class.
        c1.parentClass(); /// Calling the parent class method using the child1 object reference.
        c1.child1Class(); // Calling its own method.

        child2 c2 = new child2(); // Creating an object of the child2 class.
        c2.parentClass(); // Calling the parent class method using the child2 object reference.
        c2.child2Class();  // Calling its own method.

        
    }
}
