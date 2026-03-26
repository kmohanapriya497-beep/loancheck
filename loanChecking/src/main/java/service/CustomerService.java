package service;

import repository.CustomerRepository;
import entity.Customer;

public class CustomerService {

    CustomerRepository repo = new CustomerRepository();

    public void add(Customer c) {
        repo.addCustomer(c);
    }

    public void view() {
        repo.viewCustomers();
    }
}