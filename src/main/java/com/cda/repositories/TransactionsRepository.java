package com.cda.repositories;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cda.entities.Transactions;
import com.cda.enums.TransactionCategory;
import com.cda.enums.TransactionType;

@Repository
public interface TransactionsRepository extends JpaRepository<Transactions, Integer> {
    
    List<Transactions> findByTypeAndCategory(TransactionType type, TransactionCategory category);
    
    List<Transactions> findByDateBetween(LocalDate start, LocalDate end);
    
    List<Transactions> findByType(TransactionType type);
    
    List<Transactions> findByCategory(TransactionCategory category);
}
