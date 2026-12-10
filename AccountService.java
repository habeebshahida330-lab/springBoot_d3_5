package com.example.demo.service;

import com.example.demo.model.Account;
import java.math.BigDecimal;
import java.util.List;

public interface AccountService {
    Account createAccount(Account account);
    List<Account> getAllAccounts();
    Account getAccountById(Long id);
    Account updateAccount(Long id, Account account);
    void deleteAccount(Long id);
    List<Account> getByAccountType(String accountType);
    List<Account> getBalanceGreaterThan(BigDecimal balance);
    Account updateHolderDetails(Long id, String accountHolderName, String email);
}
