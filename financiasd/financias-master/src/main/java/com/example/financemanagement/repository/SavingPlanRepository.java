package com.example.financemanagement.repository;

import com.example.financemanagement.entity.SavingPlan;
import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface SavingPlanRepository extends JpaRepository<SavingPlan, Long> {

    SavingPlan findByGoalName(String goalName);


    List<SavingPlan> findByUser(User user);
    List<SavingPlan> findByTargetAmount(BigDecimal targetAmount);
    List<SavingPlan> findByTargetDate(LocalDate targetDate);
}