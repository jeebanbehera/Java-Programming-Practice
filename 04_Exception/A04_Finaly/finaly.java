import java.util.Scanner;

public class finaly {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("Enter your 1st number");
            int num1 =sc.nextInt();

            System.out.println("Enter your 2nd number");
            int num2 = sc.nextInt();

            int res = num1/num2;
            System.out.println("Result =" +res);
                
            // int[] arr = {10,20,30};
            // System.out.println(arr[5]);
            
        }
        catch(ArithmeticException e){
            System.out.println("Cant divide by 0");
        }
        finally{
            System.out.println("Finally block code");
        }
        sc.close();
    }

}
