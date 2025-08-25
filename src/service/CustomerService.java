package service;

import entity.Customer;
import repository.CustomerRepository;

import java.util.List;

public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository= customerRepository;
    }


    public void add(Customer customer){

        customerRepository.add(customer);
        System.out.println("Müşteri başarıyla eklendi: " +customer.getCustomer_name()+"\n");

    }

    public List<Customer> getAll(){
        return customerRepository.getAll();
    }

    public Customer getById(int id){

        return customerRepository.getById(id) ;
    }

}
