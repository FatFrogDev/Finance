package com.example.financemanagement.repository;

import com.example.financemanagement.entity.Category;
import com.example.financemanagement.entity.Transaction;
import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
   Transaction findByDescription(String description);
}
