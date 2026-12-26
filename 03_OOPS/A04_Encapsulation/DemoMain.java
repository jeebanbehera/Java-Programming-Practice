package A04_Encapsulation;

public class DemoMain {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("Jeeban");
        s1.setRoll(1);
        s1.setPh("+91-123456789");

        System.out.println(s1.getNmae());
        System.out.println(s1.getRoll());
        System.out.println(s1.getPh());
    }
}
