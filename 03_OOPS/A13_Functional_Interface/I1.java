package A13_Functional_Interface;


public interface I1 {
    void m1(); // Functional Interface

    default void m2(){
        System.out.println("Hi Good Morning");
    }
}
