package com.banking.core.loans.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.banking.core.loans.entity.Loan;
import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> { List<Loan> findByCustomerId(Long customerId); }
