package com.example.TryGain;
import com.example.TryGain.Repository.CustomerRepository;
import com.example.TryGain.entity.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerRepository customerRepository;

    @PostMapping("/create")
    public String createCustomer(@RequestBody Customer customer) {
        if (customerRepository.findByUsername(customer.getUsername()) != null) {
            return "Customer already exists!";
        }
        customerRepository.save(customer);
        return "Customer created successfully!";
    }
}