package Service;

import Domain.Account;
import Domain.Transection;
import Repository.AccountRepository;

import java.util.List;

public interface BankService {
    String OpenAccount(String name,String eamil,String accountType);
    List<Account> ListAccounts();

    void deposit(String accountNumber, Double amount, String deposit);

    void withdraw(String accountNumber, Double amount, String withdraw);

    void transfer(String fromAcc, String toAcc, Double amount, String transfer);
    List<Transection> getStatement(String account);

    List<Account> searchAccountsByCustomerName(String customerName);

}
