import java.util.Scanner;

public class Unchecked {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("Enter Your 1st Number");
            int num1 = sc.nextInt();
            System.out.println("Enter Your 2ND Number");
            int num2 = sc.nextInt();

            int res = num1/num2;
            System.out.println(res);
            sc.close();
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
    }
}
