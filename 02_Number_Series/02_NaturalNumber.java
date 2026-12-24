import java.util.Scanner;

class NaturalNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int num = sc.nextInt();

        int sum = 0;

        if(num <= 0){
            System.out.println("enter Valid number");
            sc.close();
            return;
        }
        for(int i = 1; i<= num; i++){
            sum += i;
        }
        System.out.println(sum);

        sc.close();
    }


}
