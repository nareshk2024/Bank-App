package Repository;

import Domain.Transection;


import java.util.*;
import java.util.stream.Collectors;

public class TransactionRepository {
     private final Map<String, List<Transection>> txByAccount = new HashMap<>();

    public void add(Transection transection) {
        List<Transection> list = txByAccount.computeIfAbsent(transection.getAccountNumber(),k->new ArrayList<>());
        list.add(transection);
    }

    public List<Transection> findByAccount(String account) {
        return new ArrayList<>(txByAccount.getOrDefault(account, Collections.emptyList()));
    }
}
