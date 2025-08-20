package com.example.TryGain;

import com.example.TryGain.entity.Customer;
import com.example.TryGain.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class customerLogin {

    @Autowired
    private CustomerRepository musteriRepository;

    @PostMapping("/customers/login")
    public Map<String, Object> loginCustomer(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");

        Map<String, Object> response = new HashMap<>();

        Customer customer = musteriRepository.findByUsername(username);
        if (customer != null && customer.getPassword().equals(password)) {
            response.put("status", true);
            response.put("customerId", customer.getId());
        } else {
            response.put("status", false);
            response.put("message", "Invalid username or password");
        }
        return response;
    }
}
