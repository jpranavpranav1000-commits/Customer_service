package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService service;

    @GetMapping
    public List<Customer> getAllCustomers() {

        return service.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Customer getCustomer(
            @PathVariable Integer id) {

        return service.getCustomer(id);
    }

    @PostMapping
    public Customer addCustomer(
            @RequestBody Customer customer) {

        return service.saveCustomer(customer);
    }
}
