package service;
import model.Customer;
import java.util.*;
public class CustomerService {
    private static CustomerService inst;
    private Map<String, Customer> cust = new HashMap<>();
    private CustomerService() {}
    public static CustomerService getInstance() {
        if (inst == null) {
            inst = new CustomerService();
        }
        return inst;
    }
    public void addCustomer(String e, String fname, String lname) {
        Customer customer = new Customer(fname, lname, e);
        cust.put(e, customer);
    }
    public Customer getCustomer(String customerEmail) {
        return cust.get(customerEmail);
    }
    public Collection<Customer> getAllCustomers() {
        return cust.values();
    }
}
