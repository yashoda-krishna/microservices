package com.example.controller;

import com.example.dto.BankResponseDTO;
import com.example.dto.CustomerBankTransactionDTO;
import com.example.entity.Customer;
import com.example.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // POST Customer + Bank + Transactions
    @PostMapping("/all")
    public BankResponseDTO createCustomerBankTransactions(@RequestBody CustomerBankTransactionDTO dto) {
        return customerService.saveCustomerBankTransactions(dto);
    }

    // GET all customers
    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }
}
