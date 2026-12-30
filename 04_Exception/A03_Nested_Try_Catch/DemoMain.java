import java.util.Scanner;

public class DemoMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("Enter Your 1st Number");
            int num1 = sc.nextInt();

            System.out.println("Enter Your 2nd Number");
            int num2 = sc.nextInt();
            sc.close();

            try{
                int res = num1/num2;
                System.out.println("Result = " + res );

                int[] arr = {10,20,30};
                System.out.println(arr[5]);
            }
            catch(ArithmeticException e){
                System.out.println("Cant divided by 0");
            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println("Invalid Array Index");
            }

        }
        catch(Exception e){
            System.out.println("Exception");
        }
    }
}
