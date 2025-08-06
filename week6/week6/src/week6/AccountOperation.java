package week6;

public class AccountOperation {
    public static void main(String[] args) {
        BankAccount isbank = new BankAccount("goril2", 5000, 13, "pin13");
        isbank.showPublicAccountHolder();
        isbank.showDefaultBalance();
        isbank.showProtectedAccountNumber();
        System.out.println("all acount info starts here");
        isbank.showAllAccountInfo();
        
    }
}
