package com.banking.core.customers.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.banking.core.customers.entity.Customer;
import com.banking.core.customers.repo.CustomerRepository;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerRepository repo;

    public CustomerController(CustomerRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Customer> all() {
        return repo.findAll();
    }

    @PostMapping
    public Customer create(@RequestBody Customer c) {
        return repo.save(c);
    }
}
