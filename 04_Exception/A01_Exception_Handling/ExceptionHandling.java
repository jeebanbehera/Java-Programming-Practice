import java.util.Scanner;

public class ExceptionHandling {
    public static void main(String[] args) {
        // Creating Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Taking first number from the user
        System.out.println("Enter your 1st number");
        int digit1 = sc.nextInt();

        // Taking second number from the user
        System.out.println("Enter your 2nd number");
        int digit2 = sc.nextInt();

        sc.close();


        // try block contains code that may cause an exception
        try{
            int result = digit1 / digit2 ; 
            System.out.println(result); 
        }
        // catch block handles the ArithmeticException
        catch(ArithmeticException e){
            System.out.println("Can not devide by " + digit2);
        }
    }
}
