public class Bank {
    private  final String accountNumber;
    private String accountHolderName;
    private double accountBalance;

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }


    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
    public Bank(String accountNumber, String accountHolderName, double initialDeposit){
        if(accountNumber==null || accountHolderName==null){
            System.out.println("Account number/ Name holder is mandatory");
        }
        setAccountHolderName(accountHolderName);
        if(initialDeposit<=0){
            System.out.println("Initial deposit amount cannot be less than or equal to zero");
        }
        this.accountBalance=initialDeposit;
        this.accountNumber=accountNumber;
    }
    public double withdraw(double withdrawAmt){
        double amount=0;
        if(accountBalance<withdrawAmt){
            System.out.println("Account amount is less than withdrawal amount");
        }
        else if(withdrawAmt<=0){
            System.out.println("Amount should be positive and valid");
        }
        else
            amount=withdrawAmt;
        this.accountBalance-=amount;
        return accountBalance;
    }
    public double deposit(double depositAmt){
        double amount=0;
        if(depositAmt<0)
            System.out.println("Amount must be positive and valid");
        else
            amount=depositAmt;
        this.accountBalance+=amount;
        return accountBalance;
    }

    public double getAccountBalance() {
        return accountBalance;
    }
}
