package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repository;

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer getCustomer(Integer id) {

        return repository.findById(id)
                .orElse(null);
    }

    public Customer saveCustomer(Customer customer) {
        return repository.save(customer);
    }
}