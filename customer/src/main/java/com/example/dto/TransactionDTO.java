package com.example.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDTO {
    private Long cardId;
    private String source;
    private String type;    // "DEBIT" / "CREDIT"
    private Double amount;
    private String status;  // "SUCCESS" / "FAIL"
}

