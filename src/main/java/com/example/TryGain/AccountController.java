package com.example.TryGain;
import com.example.TryGain.Repository.AccountRepository;
import com.example.TryGain.Repository.CustomerRepository;
import com.example.TryGain.entity.Account;
import com.example.TryGain.entity.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @PostMapping("/create/{customerId}")
    public String createAccount(@PathVariable Long customerId){
        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (customer == null){
            return "customer not found";
        }
        Account account = new Account();
        account.setCustomer(customer);
        account.setBalance(0.0);
        accountRepository.save(account);
        return "Account created for customer: " + customer.getUsername();
    }
}