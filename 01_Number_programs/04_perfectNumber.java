import java.util.Scanner;

class perfectNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number to check");
        int num = sc.nextInt();

        if(isPerfect(num)){
            System.out.println("Perfect Number");
        }
        else{
            System.out.println("Not Perfect Number");
        }
        sc.close();
        
    }

    static boolean isPerfect(int n){
        int sum = 0;

        for(int i=1; i<=n/2; i++){
            if(n%i == 0){
                sum += i;
            }
        }

        return sum == n;
    }

}
