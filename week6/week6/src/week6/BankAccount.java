package week6;

public class BankAccount {
    public String accountHolderName;
    double balance;
    protected int accountNumber;
    private String pin;

    public BankAccount(String accountHolderName, double balance, int accountNumber, String pin) {
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.accountNumber = accountNumber;
        this.pin = pin;
    }

    public static void main(String[] args) {
        BankAccount myAccount = new BankAccount("goril",2000,12,"pin12");
        myAccount.showPublicAccountHolder();
        myAccount.showProtectedAccountNumber();
        myAccount.showDefaultBalance();
        myAccount.showPrivatePin();

    }
    public void showPublicAccountHolder(){
        System.out.println("name is: "+this.accountHolderName);
    }
    void showDefaultBalance(){
        System.out.println("balance is: "+this.balance);
    }
    protected void showProtectedAccountNumber(){
        System.out.println("account number is: "+this.accountNumber);
    }
    private void showPrivatePin(){
        System.out.println("pin is: "+this.pin);
    }
    public void showAllAccountInfo(){
        // thislere gerek yok daha havali oluyo ama😎
        this.showDefaultBalance();
        this.showProtectedAccountNumber();
        this.showPublicAccountHolder();
        this.showPrivatePin();
    }
}
