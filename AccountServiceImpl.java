package com.example.demo.service;

import com.example.demo.exception.DuplicateResourceException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Account;
import com.example.demo.repository.AccountRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {
    private final AccountRepository repository;
    public AccountServiceImpl(AccountRepository repository) { this.repository = repository; }

    public Account createAccount(Account account) {
        account.setAccountId(null);
        if (repository.findByAccountNumber(account.getAccountNumber()).isPresent()) throw new DuplicateResourceException("Account number already exists: " + account.getAccountNumber());
        return repository.save(account);
    }
    public List<Account> getAllAccounts() { return repository.findAll(); }
    public Account getAccountById(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id)); }
    public Account updateAccount(Long id, Account account) {
        Account existing = getAccountById(id);
        if (!existing.getAccountNumber().equals(account.getAccountNumber()) && repository.findByAccountNumber(account.getAccountNumber()).isPresent()) throw new DuplicateResourceException("Account number already exists: " + account.getAccountNumber());
        existing.setAccountHolderName(account.getAccountHolderName()); existing.setAccountNumber(account.getAccountNumber());
        existing.setAccountType(account.getAccountType()); existing.setBranch(account.getBranch()); existing.setBalance(account.getBalance()); existing.setEmail(account.getEmail());
        return repository.save(existing);
    }
    public void deleteAccount(Long id) { getAccountById(id); repository.deleteById(id); }
    public List<Account> getByAccountType(String accountType) { return repository.findByAccountTypeContainingIgnoreCase(accountType); }
    public List<Account> getBalanceGreaterThan(BigDecimal balance) { return repository.findByBalanceGreaterThan(balance); }
    public Account updateHolderDetails(Long id, String accountHolderName, String email) {
        Account existing = getAccountById(id); existing.setAccountHolderName(accountHolderName); existing.setEmail(email); return repository.save(existing);
    }
}
