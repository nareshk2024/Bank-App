package Service;

import Domain.Account;
import Domain.Customer;
import Domain.Transection;
import Domain.Type;
import Exceptions.AccountNotFoundException;
import Exceptions.InsufficientFundBalanceException;
import Exceptions.ValidationException;
import Repository.AccountRepository;
import Repository.CustomerRepository;
import Repository.TransactionRepository;
import util.Validation;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class BankServiceiml implements BankService {

    AccountRepository accountRepository = new AccountRepository();
     TransactionRepository transactionRepository = new TransactionRepository();
     CustomerRepository customerRepository = new CustomerRepository();
     private final Validation<String> validateName = name->{
         if(name==null || name.isBlank()) throw new ValidationException("Name is Required");
     };
    private final Validation<String> validateEmail = email->{
        if(email==null || !email.contains("@")) throw new ValidationException("Correct email is Required");
    };

    private final Validation<Double> validatAmount = amount->{
        if(amount<0) throw new ValidationException("Enter valid Amount");
    };
    @Override
    public String OpenAccount(String name, String email, String accountType) {
        validateName.validate(name);
        validateEmail.validate(email);


        String customerId = UUID.randomUUID().toString();
       // String AccountNo = UUID.randomUUID().toString();
       Customer c = new Customer(customerId,name,email);
     customerRepository.save(c);
        int size = accountRepository.findAll().size() + 1;
        String AccountNumber = String.format("AC%06d", size);
        Account a = new Account(AccountNumber, customerId, (double) 0, accountType);
        accountRepository.save(a);
        return AccountNumber;
    }

    @Override
    public List<Account> ListAccounts() {
        return accountRepository.findAll().stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());
    }

    @Override
    public void deposit(String accountNumber, Double amount, String deposit) {
        validatAmount.validate(amount);
        Account account = accountRepository.findByNumber(accountNumber)
            .orElseThrow(()->new AccountNotFoundException("Account is Not Found"));
        account.setBalance(account.getBalance()+amount);
        Transection transection = new Transection(UUID.randomUUID().toString(),account.getAccountNumber(),amount,LocalDateTime.now(),deposit,Type.DEPOSIT);
        transactionRepository.add(transection);

    }

    @Override
    public void withdraw(String accountNumber, Double amount, String withdraw) {
        validatAmount.validate(amount);
        Account account = accountRepository.findByNumber(accountNumber)
                .orElseThrow(()->new AccountNotFoundException("Account is Not Found"));
        if(account.getBalance()<amount){
           throw new InsufficientFundBalanceException("Insufficient Balance");
        }
        account.setBalance(account.getBalance()-amount);
        Transection transection = new Transection(UUID.randomUUID().toString(),account.getAccountNumber(),amount,LocalDateTime.now(),withdraw,Type.WITHDRAW);
        transactionRepository.add(transection);

    }

    @Override
    public void transfer(String fromAcc, String toAcc, Double amount, String transfer) {
        validatAmount.validate(amount);
        Account from = accountRepository.findByNumber(fromAcc)
                .orElseThrow(()->new AccountNotFoundException("Account is Not Found"));
        Account to = accountRepository.findByNumber(toAcc)
                .orElseThrow(()->new AccountNotFoundException("Account is Not Found"));
        if(from.getBalance()<amount){
            throw new InsufficientFundBalanceException("Insufficient Balance");
        }
        from.setBalance(from.getBalance()-amount);
        to.setBalance(to.getBalance()+amount);
        Transection fromtransection= new Transection(UUID.randomUUID().toString(),from.getAccountNumber(),amount,LocalDateTime.now(),transfer,Type.TRANSECTION_OUT);
        transactionRepository.add(fromtransection);
        Transection totransection = new Transection(UUID.randomUUID().toString(),to.getAccountNumber(),amount,LocalDateTime.now(),transfer,Type.TRANSECTION_IN);
        transactionRepository.add(totransection);

    }

    @Override
    public List<Transection> getStatement(String account) {
        return transactionRepository.findByAccount(account).
                stream().sorted(Comparator.comparing(Transection::getTimeStamp))
                .collect(Collectors.toList());
    }

    @Override
    public List<Account> searchAccountsByCustomerName(String customerName) {
        validateName.validate(customerName);
        String query = (customerName==null)? "":customerName.toLowerCase();
        List<Account> result = new ArrayList<>();
        for (Customer c:customerRepository.findAll()){
            if(c.getName().toLowerCase().contains(query)){
                result.addAll(accountRepository.findByCustomerId(c.getId()));
                result.sort(Comparator.comparing(Account::getAccountNumber));
            }
        }
        return result;
    }
}

