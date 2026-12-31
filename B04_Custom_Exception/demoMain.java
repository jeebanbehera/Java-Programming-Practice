package B04_Custom_Exception;

public class demoMain {
    public static void main(String[] args) {
        Account ac1 = new Account(5000);
        ac1.withdraw(6000);
    }
}
