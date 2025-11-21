package com.banking.core.accounts.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.banking.core.accounts.entity.Account;
import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Long> { List<Account> findByCustomerId(Long customerId); }
