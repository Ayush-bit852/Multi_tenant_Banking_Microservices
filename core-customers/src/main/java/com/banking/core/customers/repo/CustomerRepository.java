package com.banking.core.customers.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.banking.core.customers.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> { }
