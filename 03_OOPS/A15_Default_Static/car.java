package A15_Default_Static;

public interface car {
    void move();
    void saftey();

    default void gps(){
        System.out.println("Google gps");
    }
    static void m1(){
        System.out.println("Static method of interface");
    }
}
