package com.example.TryGain;

import com.example.TryGain.Repository.AccountRepository;
import com.example.TryGain.entity.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/accounts")
public class accountLogin {
    @Autowired
    AccountRepository accountRepository;

    @PostMapping("/login")
    public Map<String,Object> login(@RequestBody Account account) {
        Map<String, Object> response = new HashMap<>();
        Optional<Account> dbAccount = accountRepository.findById(account.getId());
        if (dbAccount.isPresent()) {
            response.put("status", true);
            response.put("message", "success");
            response.put("AccountId", dbAccount.get().getId());
            response.put("Balance", dbAccount.get().getBalance());
            response.put("AccountName", dbAccount.get().getName());
            return response;
        } else {
            response.put("status", false);
            response.put("message", "fail");
        }
        return response;
    }
}