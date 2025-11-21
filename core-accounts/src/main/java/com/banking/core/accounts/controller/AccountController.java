package com.banking.core.accounts.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.banking.core.accounts.entity.Account;
import com.banking.core.accounts.repo.AccountRepository;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountRepository repo;

    public AccountController(AccountRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Account> all() {
        return repo.findAll();
    }

    @GetMapping("/byCustomer/{cid}")
    public List<Account> byCustomer(@PathVariable Long cid) {
        return repo.findByCustomerId(cid);
    }

    @PostMapping
    public Account create(@RequestBody Account a) {
        return repo.save(a);
    }
}
