import java.util.Scanner;

class strongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number to check Strong or Not");
        int num = sc.nextInt();
        sc.close();

        if(isStrong(num)){
            System.out.println("Strong Number");
        }
        else{
            System.out.println("Not Strong Number");
        }


    }

    static boolean isStrong(int n){
        int sum = 0;
        int temp = n;

        while(n > 0){
            int digit = n%10;
            n=n/10;
            sum = sum +factorial(digit);
        }
        return sum == temp;
    }

    static int factorial(int n){
        int fact = 1;

        for(int i=1; i<=n; i++){
            fact *= i;
        }
        return fact;
    }
}
