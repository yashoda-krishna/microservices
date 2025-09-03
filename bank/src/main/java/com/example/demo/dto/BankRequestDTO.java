package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BankRequestDTO {
    private Long customerId;
    private Double balance;
    private List<TransactionDTO> transactions;
}

