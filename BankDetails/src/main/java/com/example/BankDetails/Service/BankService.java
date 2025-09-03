package com.example.BankDetails.Service;

import com.example.BankDetails.DTO.BankCardResponse;
import com.example.BankDetails.DTo.CardDTO;
import com.example.BankDetails.Entity.BankEntity;
import com.example.BankDetails.Repository.BankRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class BankService {

    @Autowired
    private BankRepository bankRepository;

    @Autowired
    private RestTemplate restTemplate;

    // ✅ Create bank
    public BankEntity create(BankEntity bankEntity) {
        return bankRepository.save(bankEntity);
    }

    // ✅ Get all banks
    public List<BankEntity> getAll() {
        return bankRepository.findAll();
    }

    // ✅ Get bank by ID
    public Optional<BankEntity> getById(Long id) {
        return bankRepository.findById(id);
    }

    // ✅ Update bank details
    public String update(Long id, BankEntity bankEntity) {
        Optional<BankEntity> entity = bankRepository.findById(id);
        if (entity.isPresent()) {
            BankEntity update = entity.get();
            update.setCustomerId(bankEntity.getCustomerId());
            update.setBalance(bankEntity.getBalance());
            update.setName(bankEntity.getName());
            bankRepository.save(update);
            return "Bank details updated";
        } else {
            return "Bank details not updated";
        }
    }

    // ✅ Save bank
    public BankEntity save(BankEntity bankEntity) {
        return bankRepository.save(bankEntity);
    }

    // ✅ Delete bank by ID
    public String deleteByID(Long id) {
        Optional<BankEntity> bankEntity = bankRepository.findById(id);
        if (bankEntity.isPresent()) {
            bankRepository.deleteById(id);
            return "Deleted successfully";
        } else {
            return "No details found with id " + id;
        }
    }

    // ✅ Get bank details + cards + transactions
    public List<BankCardResponse> getCardWithTransactions(Long customerId) {
        List<BankEntity> banks = bankRepository.findByCustomerId(customerId);
        List<BankCardResponse> responseList = new ArrayList<>();

        for (BankEntity bank : banks) {
            try {
                String cardServiceUrl = "http://10.0.7.113:8081/map/getCardAndTrans/" + bank.getCustomerId();
                System.out.println("🔹 Fetching cards for Customer ID: " + bank.getCustomerId());

                CardDTO[] cardArray = restTemplate.getForObject(cardServiceUrl, CardDTO[].class);

                if (cardArray == null) {
                    System.out.println("No cards found for customer " + bank.getCustomerId());
                    responseList.add(new BankCardResponse(bank, Collections.emptyList()));
                    continue;
                }

                List<CardDTO> cards = Arrays.asList(cardArray);

                // Log each card for debugging
                cards.forEach(card -> System.out.println(card.toString()));

                // Calculate total available balance safely
                double totalAvailable = cards.stream()
                        .mapToDouble(c -> c.getAvailableBalance() != null ? c.getAvailableBalance() : 0.0)
                        .sum();

                // Update bank balance and save
                bank.setBalance(totalAvailable);
                bankRepository.save(bank);

                responseList.add(new BankCardResponse(bank, cards));

            } catch (Exception e) {
                System.err.println("Error fetching cards for customer ID: " + bank.getCustomerId());
                e.printStackTrace();
                responseList.add(new BankCardResponse(bank, Collections.emptyList()));
            }
        }

        return responseList;
    }

}
