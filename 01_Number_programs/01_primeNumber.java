class primeNumber{
    public static void main(String[] args) {
        System.out.println(isPrime());
    }

    static boolean isPrime(){
        int n = 5;
        int count = 0;

        for(int i=1; i<=n; i++){
            if(n%i == 0){
                count++;
            }
        }
        if(count != 2){
            return false;
        }
        else{
            return true;
        }
    }
}