import java.util.Scanner;

class primeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number");
        int num = sc.nextInt();
        sc.close();

        // int count = 0;

        for (int i = 2; i <= num; i++) {
            int count = 0;

            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    count++;
                }
            }
            if(count == 2){
                System.out.println(i);
            }
        }

    }
}
