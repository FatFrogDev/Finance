package com.example.financemanagement.repository;

import com.example.financemanagement.entity.SavingMovement;
import com.example.financemanagement.entity.SavingPlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface SavingMovementRepository extends JpaRepository<SavingMovement, Long> {

    List<SavingMovement> findBySavingPlan(SavingPlan savingPlan);


    List<SavingMovement> findByMovementType(String movementType);
    List<SavingMovement> findByAmount(BigDecimal amount);
    List<SavingMovement> findByMovementDate(LocalDateTime movementDate);
}