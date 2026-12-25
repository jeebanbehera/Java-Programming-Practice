import java.util.Scanner;

class EvenNumber {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number");
        int num = sc.nextInt();
        sc.close();


        for(int i=0; i<=num; i++){
            if(i % 2 == 0){
                System.out.println(i);
            }
        }
    }
}
