import java.util.Scanner;

class oddNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter limit to find odd number");
        int limitNumber = sc.nextInt();
        sc.close();

        for(int i=0; i<=limitNumber; i++){
            if(i % 2 != 0){
                System.out.println(i);
            }
        }
    }
}
