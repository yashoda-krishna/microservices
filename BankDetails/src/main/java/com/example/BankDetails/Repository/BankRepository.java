package com.example.BankDetails.Repository;

import com.example.BankDetails.Entity.BankEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BankRepository extends JpaRepository<BankEntity,Long > {
    List<BankEntity> findByCustomerId(Long customer_id);
}
