import java.util.Scanner;

public class Throw {
    public static void main(String[] args) {
        System.out.println("Enter Your Age");
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        sc.close();

        // Manually throwing an exception using the throw keyword
        if(age < 18){
            throw new ArithmeticException("You are not eligible for vote");
        }
        // Executed only when the age is 18 or above
        System.out.println("You are eligible for vote");

    }
}
