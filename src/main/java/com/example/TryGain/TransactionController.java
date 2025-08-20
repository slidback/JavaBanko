package com.example.TryGain;

import com.example.TryGain.entity.Account;
import com.example.TryGain.entity.Transactions;
import com.example.TryGain.Repository.AccountRepository;
import com.example.TryGain.Repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

import com.example.TryGain.Repository.CustomerRepository;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @PostMapping
    public Transactions createTransaction(@RequestBody Transactions transaction) {
        transaction.setTransactionDate(LocalDateTime.now());
        return transactionRepository.save(transaction);
    }

    @PutMapping("/{id}/withdraw/{amount}")
    public Transactions withdraw(@PathVariable Long accountId, @PathVariable double amount) {
        Account account = accountRepository.findById(accountId).orElse(null);
        if (account == null || account.getBalance() < amount) return null;
        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);

        Transactions transaction = new Transactions();
        transaction.setBalanceMinus(-amount);
        transaction.setTransactionDate(java.time.LocalDateTime.now());
        transaction.setAccount(account);
        return transactionRepository.save(transaction);
    }


    @PutMapping("/{accountId}/deposit/{amount}")
    public Transactions deposit(@PathVariable Long accountId, @PathVariable double amount) {
        Account account = accountRepository.findById(accountId).orElse(null);
        if (account == null) return null;
        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);

        Transactions transaction = new Transactions();
        transaction.setBalance(amount);
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setAccount(account);
        return transactionRepository.save(transaction);
    }
}
