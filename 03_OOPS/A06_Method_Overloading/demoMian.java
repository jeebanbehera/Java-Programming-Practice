package A06_Method_Overloading;

public class demoMian {
    public static void main(String[] args) {
        m1 m = new m1(); // Creating an object of m1 class
        m.student();// Calling method without parameters
        m.student("jeeban");// Calling overloaded method with one String argument
        m.student("jeeban", 1);// Calling overloaded method with String and int arguments
    }
}
