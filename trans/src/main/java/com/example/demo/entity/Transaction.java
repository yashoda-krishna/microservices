package com.example.demo.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long cardId;         // link to Card
    private String source;       // e.g. "Amazon"
    private String type;         // "DEBIT" or "CREDIT"
    private Double amount;
    private String status;       // "SUCCESS" or "FAILED"
    private LocalDateTime localDateTime = LocalDateTime.now();
}