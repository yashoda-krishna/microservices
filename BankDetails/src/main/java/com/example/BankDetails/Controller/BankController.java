package com.example.BankDetails.Controller;

import com.example.BankDetails.Entity.BankEntity;
import com.example.BankDetails.Service.BankService;
import com.example.BankDetails.DTO.BankCardResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/bank")
public class BankController {

    @Autowired
    private BankService bankService;

    // ✅ Get all banks
    @GetMapping
    public List<BankEntity> findAll() {
        return bankService.getAll();
    }

    // ✅ Get bank by ID
    @GetMapping("/{id}")
    public Optional<BankEntity> findById(@PathVariable Long id) {
        return bankService.getById(id);
    }

    // ✅ Create new bank entry
    @PostMapping
    public BankEntity createBank(@RequestBody BankEntity bankEntity) {
        return bankService.create(bankEntity);
    }

    // ✅ Update bank by ID
    @PutMapping("/{id}")
    public String update(@PathVariable Long id, @RequestBody BankEntity bankEntity) {
        return bankService.update(id, bankEntity);
    }

    // ✅ Delete bank by ID
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return bankService.deleteByID(id);
    }

    // ✅ Get bank details + cards + transactions for a specific customer
    @GetMapping("/getwithcard/{customer_id}")
    public List<BankCardResponse> getBankWithCards(@PathVariable("customer_id") Long customer_id) {
        return bankService.getCardWithTransactions(customer_id);
    }
}
