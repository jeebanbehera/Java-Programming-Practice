import java.util.Scanner;

class Fibonachi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number to check Fibonachi Series");
        int input = sc.nextInt();


        int a = 0;
        int b = 1;
        int c;

        for(int i=0; i<=input; i++){

            System.out.println(a + " ");
            c = a+b;
            a = b;
            b = c;

        }
        sc.close();
    }
}
