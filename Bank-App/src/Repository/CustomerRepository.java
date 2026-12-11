package Repository;

import Domain.Account;
import Domain.Customer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomerRepository {
    private final Map<String, Customer> CustomerByID = new HashMap<>();



    public List<Customer> findAll() {
        return new ArrayList<>(CustomerByID.values());
    }
    public  void save(Customer c) {
        CustomerByID.put(c.getId(),c);
    }
}
