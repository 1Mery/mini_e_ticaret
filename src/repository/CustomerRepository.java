package repository;

import entity.Customer;

import java.util.ArrayList;
import java.util.List;


public class CustomerRepository implements IRepository<Customer> {
    private List<Customer> customers = new ArrayList<>();

    public void add(Customer customer){
        customers.add(customer);
    }

    public List<Customer> getAll() {
        return customers;
    }

    public Customer getById(int id) {
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                return customer;
            }
        }
        return null;
    }
    }
