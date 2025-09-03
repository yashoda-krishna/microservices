package com.example.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankRequestDTO {
    private Long customerId;
    private Double balance;
    private List<TransactionDTO> transactions;
}
