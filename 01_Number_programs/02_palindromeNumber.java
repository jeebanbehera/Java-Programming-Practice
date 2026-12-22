class palindromeNumber {
    public static void main(String[] args) {
        if(isPalindrome(121)){
            System.out.println("Palindrome Number");
        }
        else{
            System.out.println("Not Palindrome Number");
        }
    }

    static boolean isPalindrome(int n){
        int rev = 0;
        int temp = n;

        while(n > 0){
            int digit = n%10;
            rev = rev * 10 + digit;
            n = n/10;
        }

        return temp == rev;
    }
}
