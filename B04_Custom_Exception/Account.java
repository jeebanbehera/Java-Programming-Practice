package B04_Custom_Exception;

public class Account{
    int balance;

    public Account(int balance){
        this.balance = balance;
    }

    public void withdraw(int ammount){
        if(balance < ammount){
            throw new InsufficiantBalanceException("Ask "+ ammount + "Balance "+ balance);
        }
        
        System.out.println("Before Withdraw " + balance);
        balance -= ammount;
        System.out.println("After Withdraw " + balance); 
    }
}