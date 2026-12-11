package Repository;

import Domain.Account;
import Domain.Transection;

import java.util.*;

public class AccountRepository {
    private final Map<String, Account> accountByNumber = new HashMap<>();
    public void save(Account account){
        accountByNumber.put(account.getAccountNumber(),account);
    }

    public List<Account> findAll() {
        return new ArrayList<>(accountByNumber.values());
    }

    public Optional<Account> findByNumber(String accountNumber) {
        return Optional.ofNullable(accountByNumber.get(accountNumber));
    }


    public List< Account> findByCustomerId(String id) {
        List<Account> result = new ArrayList<>();
        for (Account a:accountByNumber.values()){
            if(a.getCustomerId().equals(id)){
                result.add(a);
            }
        }
        return result;
    }
}
