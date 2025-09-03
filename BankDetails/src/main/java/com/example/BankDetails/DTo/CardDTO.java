package com.example.BankDetails.DTo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CardDTO {
    private Long id;
    private Long customer_id;
    private String cardNumber;
    private Double limitAmount;
    private Double usedAmount;
    private Double availableBalance;
    private Boolean active;
    private List<TransactionDto> transactions;

    // Default constructor for Jackson
    public CardDTO() {
    }
}


