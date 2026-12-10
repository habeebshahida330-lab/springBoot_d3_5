package com.example.demo.dao;

import com.example.demo.model.Account;
import com.example.demo.repository.AccountRepository;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Component
public class AccountDaoImpl implements AccountDao {
    private final AccountRepository repository;
    public AccountDaoImpl(AccountRepository repository) { this.repository = repository; }

    public Account save(Account account) { return repository.save(account); }
    public List<Account> findAll() { return repository.findAll(); }
    public Optional<Account> findById(Long id) { return repository.findById(id); }
    public void deleteById(Long id) { repository.deleteById(id); }
    public Optional<Account> findByAccountNumber(String accountNumber) { return repository.findByAccountNumber(accountNumber); }
    public List<Account> findByAccountType(String accountType) { return repository.findByAccountTypeContainingIgnoreCase(accountType); }
    public List<Account> findBalanceGreaterThan(BigDecimal balance) { return repository.findByBalanceGreaterThan(balance); }
}
