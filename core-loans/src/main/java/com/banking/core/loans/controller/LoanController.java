package com.banking.core.loans.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.banking.core.loans.entity.Loan;
import com.banking.core.loans.repo.LoanRepository;

@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanRepository repo;

    public LoanController(LoanRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Loan> all() {
        return repo.findAll();
    }

    @PostMapping
    public Loan create(@RequestBody Loan l) {
        return repo.save(l);
    }
}
