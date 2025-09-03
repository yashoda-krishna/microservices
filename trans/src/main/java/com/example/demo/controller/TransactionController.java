package com.example.demo.controller;



import com.example.demo.entity.Transaction;
import com.example.demo.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // CREATE
    @PostMapping
    public Transaction createTransaction(@RequestBody Transaction tx) {
        return transactionService.saveTransaction(tx);
    }

    // READ all
    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }

    // READ by id
    @GetMapping("/{id}")
    public Transaction getTransactionById(@PathVariable Long id) {
        return transactionService.getTransactionById(id);
    }

    // READ by cardId
    @GetMapping("/card/{cardId}")
    public List<Transaction> getTransactionsByCard(@PathVariable Long cardId) {
        return transactionService.getTransactionsByCard(cardId);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
        return "Transaction with id " + id + " deleted!";
    }
}
