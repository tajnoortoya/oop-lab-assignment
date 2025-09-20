
public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    public BankAccount(String accountNumber,String accountHolderName,double balance)
    {
        this.accountNumber=accountNumber;
        this.accountHolderName=accountHolderName;
        this.balance=balance;

    }
    public void deposit(double amount)
    {
        balance+=amount;
    }
    public void withdraw(double amount)
    {
        if(amount<=balance)
        balance-=amount;
        else
        System.out.println("Insufficient Balance");
    }
    public double display()
    {
        return balance;
    }
    public double calculateInterest(double rate)
    {
        return balance * rate / 100;
        
    }

    
}


