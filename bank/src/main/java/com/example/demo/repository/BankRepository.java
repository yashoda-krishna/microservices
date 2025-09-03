package com.example.demo.repository;


import com.example.demo.entity.Bank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BankRepository extends JpaRepository<Bank, Long> {
    Optional<Bank> findByCustomerId(Long customerId);
}
