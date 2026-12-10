package com.example.demo.dao;

import com.example.demo.model.Account;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface AccountDao {
    Account save(Account account);
    List<Account> findAll();
    Optional<Account> findById(Long id);
    void deleteById(Long id);
    Optional<Account> findByAccountNumber(String accountNumber);
    List<Account> findByAccountType(String accountType);
    List<Account> findBalanceGreaterThan(BigDecimal balance);
}
