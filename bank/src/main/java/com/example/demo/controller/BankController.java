package com.example.demo.controller;

import com.example.demo.dto.BankRequestDTO;
import com.example.demo.dto.BankResponseDTO;
import com.example.demo.entity.Bank;
import com.example.demo.service.BankService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bank")
public class BankController {

    private final BankService bankService;

    public BankController(BankService bankService) {
        this.bankService = bankService;
    }

    // CREATE only Bank
    @PostMapping("/only")
    public Bank createBank(@RequestBody Bank bank) {
        return bankService.saveBank(bank);
    }

    // CREATE Bank + Transactions
    @PostMapping("/with-transactions")
    public BankResponseDTO createBankWithTransactions(@RequestBody BankRequestDTO bankRequest) {
        return bankService.createBankWithTransactions(bankRequest);
    }

    // READ Bank + Transactions by Customer ID
    @GetMapping("/customer/{customerId}")
    public BankResponseDTO getBankDetails(@PathVariable Long customerId) {
        return bankService.getBankDetails(customerId);
    }

    // READ Bank + Transactions by Bank ID
    @GetMapping("/{id}")
    public BankResponseDTO getBank(@PathVariable Long id) {
        return bankService.getBankWithTransactions(id);
    }
}
