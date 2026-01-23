package com.budgetia.transactionservice.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.budgetia.transactionservice.dto.CreateTransactionRequest;
import com.budgetia.transactionservice.model.Transaction;
import com.budgetia.transactionservice.model.TransactionType;
import com.budgetia.transactionservice.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "http://localhost:65185") // port Flutter Web
// @CrossOrigin(origins = "*")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    // CREATE
    // @PostMapping
    // public Transaction create(@RequestBody Transaction t) {
    //     return service.create(t);
    // }

    //new create
    @PostMapping
public Transaction create(@RequestBody CreateTransactionRequest request) {
    return service.create(request);
}


    // READ (filter)
    // Exemple: /api/transactions?userId=U1&type=EXPENSE&from=2026-01-01&to=2026-01-31
    @GetMapping
    public List<Transaction> filter(
            @RequestParam String userId,
            @RequestParam(required = false) TransactionType type,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to
    ) {
        return service.filter(userId, type, from, to);
    }

    // READ by id
    @GetMapping("/{id}")
    public Transaction getById(@PathVariable String id) {
        return service.getById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Transaction update(@PathVariable String id, @RequestBody Transaction t) {
        return service.update(id, t);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
