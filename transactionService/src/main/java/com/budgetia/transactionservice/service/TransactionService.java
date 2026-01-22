package com.budgetia.transactionservice.service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.budgetia.transactionservice.model.Transaction;
import com.budgetia.transactionservice.model.TransactionType;
import com.budgetia.transactionservice.repository.TransactionRepository;

@Service
public class TransactionService {

    private final TransactionRepository repo;

    public TransactionService(TransactionRepository repo) {
        this.repo = repo;
    }

    public Transaction create(Transaction t) {
        t.setId(null);                 // sécurité
        t.setCreatedAt(new Date());    // auto
        if (t.getIsRecurrent() == null) t.setIsRecurrent(false);
        if (!Boolean.TRUE.equals(t.getIsRecurrent())) t.setRecurrenceId(null);
        return repo.save(t);
    }

    public List<Transaction> getAllByUser(String userId) {
        return repo.findByUserId(userId);
    }

    public List<Transaction> filter(String userId, TransactionType type, LocalDate from, LocalDate to) {
        if (type != null && from != null && to != null) {
            return repo.findByUserIdAndTypeAndDateBetween(userId, type, from, to);
        }
        if (from != null && to != null) {
            return repo.findByUserIdAndDateBetween(userId, from, to);
        }
        if (type != null) {
            return repo.findByUserIdAndType(userId, type);
        }
        return repo.findByUserId(userId);
    }

    public Transaction getById(String id) {
        return repo.findById(id).orElse(null);
    }

    public Transaction update(String id, Transaction updated) {
        Transaction old = repo.findById(id).orElse(null);
        if (old == null) return null;

        old.setUserId(updated.getUserId());
        old.setType(updated.getType());
        old.setAmount(updated.getAmount());
        old.setDate(updated.getDate());
        old.setCategory(updated.getCategory());
        old.setDescription(updated.getDescription());
        old.setIsRecurrent(updated.getIsRecurrent());

        if (Boolean.TRUE.equals(updated.getIsRecurrent())) {
            old.setRecurrenceId(updated.getRecurrenceId());
        } else {
            old.setRecurrenceId(null);
        }

        return repo.save(old);
    }

    public void delete(String id) {
        repo.deleteById(id);
    }
}

