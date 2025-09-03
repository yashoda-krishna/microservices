package com.example.BankDetails.DTo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionDto {
    private Long id;
    private Long cardId;
    private String source;
    private String type;
    private Double amount;
    private String status;
    private String localDateTime;
}
