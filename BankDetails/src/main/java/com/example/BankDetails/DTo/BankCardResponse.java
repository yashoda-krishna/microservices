package com.example.BankDetails.DTO;

import com.example.BankDetails.DTo.CardDTO;
import com.example.BankDetails.Entity.BankEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data

@NoArgsConstructor
public class BankCardResponse {

    private BankEntity bankEntity;
    private List<CardDTO> cards;

    // ✅ Remove separate transactions list
    // Because transactions will come inside each CardDTO from Card Service

    // ✅ Use this constructor when you have bank + multiple cards
    public BankCardResponse(BankEntity bankEntity, List<CardDTO> cards) {
        this.bankEntity = bankEntity;
        this.cards = cards;
    }
}
