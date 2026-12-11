package Domain;

public class Account {
   private String AccountNumber;
   private String CustomerId;
   private double balance;
   private String AccountType;

    public Account(String accountNumber, String customerId, double balance, String accountType) {
        AccountNumber = accountNumber;
        CustomerId = customerId;
        this.balance = balance;
        AccountType = accountType;
    }

    public String getAccountNumber() {
        return AccountNumber;
    }

    public String getCustomerId() {
        return CustomerId;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {
        return AccountType;
    }

    public void setAccountNumber(String accountNumber) {
        AccountNumber = accountNumber;
    }

    public void setCustomerId(String customerId) {
        CustomerId = customerId;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setAccountType(String accountType) {
        AccountType = accountType;
    }
}
