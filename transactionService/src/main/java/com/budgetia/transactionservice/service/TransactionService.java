package com.budgetia.transactionservice.service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.budgetia.transactionservice.client.RecurrenceClient;
import com.budgetia.transactionservice.dto.CreateTransactionRequest;
import com.budgetia.transactionservice.dto.RecurrenceCreatePayload;
import com.budgetia.transactionservice.model.Transaction;
import com.budgetia.transactionservice.model.TransactionType;
import com.budgetia.transactionservice.repository.TransactionRepository;

@Service
public class TransactionService {

    private final TransactionRepository repo;
    private final RecurrenceClient recurrenceClient;

    public TransactionService(TransactionRepository repo, RecurrenceClient recurrenceClient) {
        this.repo = repo;
        this.recurrenceClient = recurrenceClient;
    }

    // public Transaction create(Transaction t) {
    //     t.setId(null);                 // sécurité
    //     t.setCreatedAt(new Date());    // auto
    //     if (t.getIsRecurrent() == null) t.setIsRecurrent(false);
    //     if (!Boolean.TRUE.equals(t.getIsRecurrent())) t.setRecurrenceId(null);
    //     return repo.save(t);
    // }

    //NEW CREATE
    public Transaction create(CreateTransactionRequest req) {

    String recurrenceId = null;

    if (Boolean.TRUE.equals(req.getIsRecurrent())) {

        RecurrenceCreatePayload payload = new RecurrenceCreatePayload();
        payload.userId = req.getUserId();
        payload.type = req.getType().name();
        payload.amount = req.getAmount();
        payload.category = req.getCategory();

        payload.frequency = req.getRecurrence().getFrequency().name();
        payload.startDate = req.getRecurrence().getStartDate();
        payload.endDate = req.getRecurrence().getEndDate();
        payload.occurrencesCount = req.getRecurrence().getOccurrencesCount();
        payload.dayOfMonth = req.getRecurrence().getDayOfMonth();
        payload.dayOfWeek = req.getRecurrence().getDayOfWeek() != null
                ? req.getRecurrence().getDayOfWeek().name()
                : null;

        

        recurrenceId = recurrenceClient.createRecurrence(payload);

    }

    Transaction t = new Transaction();
    t.setUserId(req.getUserId());
    t.setType(req.getType());
    t.setAmount(req.getAmount());
    t.setDate(req.getDate());
    t.setCategory(req.getCategory());
    t.setDescription(req.getDescription());
    t.setIsRecurrent(req.getIsRecurrent());
    t.setRecurrenceId(recurrenceId);
    t.setCreatedAt(new Date());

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

