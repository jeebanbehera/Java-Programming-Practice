package A08_Polymorphism.A01_Compile_time_polymorphism;
public class calculator {
    public static void main(String[] args) {
        calculator c = new calculator();
        c.c1();
        c.c1(5, 5);
        c.c1(5, 5, 5);
    }

    public void c1(){
        int res = 10+20; // default 
        System.out.println(res);
    }

    public void c1(int a, int b){
        int res = a+b;
        System.out.println("A + B  : " + res);
    }

    public void c1(int a, int b, int c){
        int res = a+b+c;
        System.out.println("Result of A  + B  + C : " + res);
    }
}
