package com.example.financemanagement.repository;

import com.example.financemanagement.entity.FinalFinancialProjection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface FinalFinacialProjectionRepository extends JpaRepository<FinalFinancialProjection, Long> {

    List<FinalFinancialProjection> findByTargetDate(LocalDate targetDate);
}