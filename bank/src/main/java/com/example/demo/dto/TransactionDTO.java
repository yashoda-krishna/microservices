package com.example.demo.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDTO {
    private Long id;
    private Long cardId;
    private String source;
    private String type;          // "DEBIT" or "CREDIT"
    private Double amount;
    private String status;        // "SUCCESS" / "FAILED"
    private LocalDateTime localDateTime;
}
