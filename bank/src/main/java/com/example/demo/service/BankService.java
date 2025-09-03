package com.example.demo.service;


import com.example.demo.dto.BankRequestDTO;
import com.example.demo.dto.BankResponseDTO;
import com.example.demo.dto.TransactionDTO;

import com.example.demo.entity.Bank;
import com.example.demo.repository.BankRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class BankService {

    private final BankRepository bankRepository;
    private final RestTemplate restTemplate;

    private static final String TRANSACTION_SERVICE_URL = "http://localhost:9094/transactions";

    public BankService(BankRepository bankRepository, RestTemplate restTemplate) {
        this.bankRepository = bankRepository;
        this.restTemplate = restTemplate;
    }

    // Create or Update Bank
    public Bank saveBank(Bank bank) {
        return bankRepository.save(bank);
    }

    // Fetch Bank by Customer Id + Transactions
    public BankResponseDTO getBankDetails(Long customerId) {
        Bank bank = bankRepository.findByCustomerId(customerId)
                .orElseThrow(() -> new RuntimeException("Bank not found for customer " + customerId));

        // fetch transactions from transaction service
        TransactionDTO[] txArray = restTemplate.getForObject(
                TRANSACTION_SERVICE_URL, TransactionDTO[].class);

        List<TransactionDTO> transactions = Arrays.asList(txArray != null ? txArray : new TransactionDTO[0]);

        return new BankResponseDTO(
                bank.getId(),
                bank.getCustomerId(),
                bank.getBalance(),
                transactions
        );
    }


    public BankResponseDTO createBankWithTransactions(BankRequestDTO request) {
        // Save bank details
        Bank bank = new Bank();
        bank.setCustomerId(request.getCustomerId());
        bank.setBalance(request.getBalance());
        Bank savedBank = bankRepository.save(bank);

        // Post transactions to transaction-service
        List<TransactionDTO> savedTransactions = new ArrayList<>();
        for (TransactionDTO tx : request.getTransactions()) {
            TransactionDTO savedTx = restTemplate.postForObject(
                    "http://localhost:9094/transactions",
                    tx,
                    TransactionDTO.class
            );
            savedTransactions.add(savedTx);
        }

        // Return combined response
        return new BankResponseDTO(
                savedBank.getId(),
                savedBank.getCustomerId(),
                savedBank.getBalance(),
                savedTransactions
        );
    }

    public BankResponseDTO getBankWithTransactions(Long bankId) {
        Bank bank = bankRepository.findById(bankId)
                .orElseThrow(() -> new RuntimeException("Bank not found"));

        TransactionDTO[] transactions = restTemplate.getForObject(
                "http://localhost:9094/transactions",
                TransactionDTO[].class
        );

        return new BankResponseDTO(
                bank.getId(),
                bank.getCustomerId(),
                bank.getBalance(),
                Arrays.asList(transactions)
        );
    }
}
