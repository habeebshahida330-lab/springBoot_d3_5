package com.example.demo.controller;

import com.example.demo.model.Account;
import com.example.demo.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService service;
    public AccountController(AccountService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Account> createAccount(@Valid @RequestBody Account account) { return ResponseEntity.status(HttpStatus.CREATED).body(service.createAccount(account)); }
    @GetMapping
    public List<Account> getAllAccounts() { return service.getAllAccounts(); }
    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable Long id) { return service.getAccountById(id); }
    @PutMapping("/{id}")
    public Account updateAccount(@PathVariable Long id, @Valid @RequestBody Account account) { return service.updateAccount(id, account); }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable Long id) { service.deleteAccount(id); return ResponseEntity.noContent().build(); }

    @GetMapping("/type/{accountType}")
    public List<Account> getByType(@PathVariable String accountType) { return service.getByAccountType(accountType); }
    @GetMapping("/search/type")
    public List<Account> searchByType(@RequestParam String name) { return service.getByAccountType(name); }
    @GetMapping("/balance/above-100000")
    public List<Account> getBalanceAbove100000() { return service.getBalanceGreaterThan(new BigDecimal("100000")); }
    @PatchMapping("/{id}/holder")
    public Account updateHolderDetails(@PathVariable Long id, @RequestParam String accountHolderName, @RequestParam String email) { return service.updateHolderDetails(id, accountHolderName, email); }
}
