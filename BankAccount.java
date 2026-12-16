class BankAccount{
    private String AccountNumber;
    private String holderName;
    private double balance;


    public BankAccount(String AccountNumber, String holderName, double initialbalance){
        this.AccountNumber = AccountNumber;
        this.holderName = holderName;
        if (initialbalance >= 0){
            this.balance = initialbalance;
        }
        else{
            this.balance = 0;
            System.out.println("Initial balance cann't to ba negative. Setting balance to $0.00.");
        }

    }
    public void deposit(double amount){
        if(amount > 0){
            balance += amount;
            System.out.println("Int");
        }

    }

}
    