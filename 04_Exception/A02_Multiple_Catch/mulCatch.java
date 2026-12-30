import java.util.Scanner;

public class mulCatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("Enter your 1st Number");
            int num1 = sc.nextInt();

            System.out.println("Enter your 2nd Number");
            int num2 = sc.nextInt();

            int res = num1/num2;
            

            int arr[] = {10,20,30};
            System.out.println(arr[5]);

            System.out.println("Result " + res);


        }
        // Handling arithmetic exceptions (e.g., division by zero)
        catch(ArithmeticException e){
            System.out.println("Cant divide by  0");
        }
        // Handling invalid array index exceptions
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array index is out of range");
        }
        // Handling any other type of exception
        catch(Exception e){
            System.out.println("Something went wrong");
        }
        sc.close();
    }
}
