package com.example.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerBankTransactionDTO {
    // Customer fields
    private String name;
    private String email;
    private String phone;

    // Bank fields
    private Long customerId;
    private Double balance;

    // Transactions
    private List<TransactionDTO> transactions;
}

