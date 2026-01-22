package com.budgetia.transactionservice.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.budgetia.transactionservice.model.Transaction;
import com.budgetia.transactionservice.model.TransactionType;

public interface TransactionRepository extends MongoRepository<Transaction, String> {

    List<Transaction> findByUserId(String userId);

    List<Transaction> findByUserIdAndType(String userId, TransactionType type);

    List<Transaction> findByUserIdAndDateBetween(String userId, LocalDate from, LocalDate to);

    List<Transaction> findByUserIdAndTypeAndDateBetween(String userId, TransactionType type, LocalDate from, LocalDate to);
}
