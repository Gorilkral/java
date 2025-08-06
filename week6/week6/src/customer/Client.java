package customer;

import week6.BankAccount;


public class Client extends BankAccount {
    public Client() {
        super("goril3", 3500, 14, "pin14");
    }
    public static void main(String[] args) {
        Client akbank = new Client();
        akbank.showProtectedAccountNumber();
        akbank.showPublicAccountHolder();
        akbank.showAllAccountInfo();

    }
}
