package com.example.BankDetails.DTo;



import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CardServiceResponse {
    private List<TransactionDto> transactions;

    // You might have other fields here if they exist in the response
    // Add them as you discover them from the debug endpoint

    @Override
    public String toString() {
        return "CardServiceResponse{" +
                "transactions=" + (transactions != null ? transactions.size() : 0) + " transactions" +
                '}';
    }
}