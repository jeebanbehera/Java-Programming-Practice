 class Armstrong {
    public static void main(String[] args) {
        if(isArmstrong(153)){
            System.out.println("Armstrong nmber");
        }
        else{
            System.out.println("Not Armstrong number");
        }
    }

    static boolean isArmstrong(int n){
        int count  = count(n);
        int val = 0;
        int temp = n;
        while(n > 0){
            int digit = n%10;
            val = val +power(digit,count);
            n=n/10;
        }

        return temp == val;
    }

    static int count(int n){
        int count = 0;

        while(n > 0){
            n=n/10;
            count++;
        }
        return count;
    }

    static int power(int m, int e){
        int pow = 1;

        for(int i=1; i<=e; i++){
            pow = pow * m;
        }
        return pow;
    }
}
