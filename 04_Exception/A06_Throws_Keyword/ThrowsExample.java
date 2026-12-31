import java.io.IOException;
import java.util.Scanner;

public class ThrowsExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("Enter Your Age");
            int age = sc.nextInt();
            checkAge(age);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }

    public static void checkAge(int age) throws IllegalArgumentException {
        if(age <= 0){
            throw new IllegalArgumentException("Age can not be 0 or less then 0");
        }
        else if (age < 18) {
            System.out.println("You are not eligible for driving");
        }
        else{
            System.out.println("You are eligible for driving");
        }
        
    }
}
