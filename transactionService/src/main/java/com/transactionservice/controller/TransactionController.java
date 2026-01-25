package com.transactionservice.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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
import org.springframework.web.server.ResponseStatusException;

import com.transactionservice.dto.CreateTransactionRequest;
import com.transactionservice.model.Transaction;
import com.transactionservice.model.TransactionType;
import com.transactionservice.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
// @CrossOrigin(origins = "http://localhost:65185") // Flutter Web
public class TransactionController {

    private final TransactionService service;



    public TransactionController(TransactionService service ) {
        this.service = service;
    }

    // =========================================================
    // 🔐 UTILS
    // =========================================================
    private String getAuthenticatedUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getPrincipal() == null) {
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Missing or invalid JWT"
            );
        }
        return (String) auth.getPrincipal(); // Firebase UID depuis JWT
    }

    // =========================================================
    // CREATE
    // =========================================================
    @PostMapping
    public Transaction create(@RequestBody CreateTransactionRequest request) {
        String userId = getAuthenticatedUserId();
        return service.create(request, userId);
    }

    // =========================================================
    // READ (FILTER)
    // Exemple :
    // /api/transactions?type=EXPENSE&from=2026-01-01&to=2026-01-31
    // =========================================================
    @GetMapping
    public List<Transaction> filter(
            @RequestParam(required = false) TransactionType type,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to
    ) {
        String userId = getAuthenticatedUserId();
        return service.filter(userId, type, from, to);
    }

    // =========================================================
    // READ BY ID (sécurisé)
    // =========================================================
    @GetMapping("/{id}")
    public Transaction getById(@PathVariable String id) {
        String userId = getAuthenticatedUserId();
        return service.getById(id, userId);
    }

    // =========================================================
    // UPDATE (sécurisé)
    // =========================================================
    @PutMapping("/{id}")
    public Transaction update(
            @PathVariable String id,
            @RequestBody Transaction t
    ) {
        String userId = getAuthenticatedUserId();
        return service.update(id, t, userId);
    }

    // =========================================================
    // DELETE (sécurisé)
    // =========================================================
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        String userId = getAuthenticatedUserId();
        service.delete(id, userId);
    }

    //imane ajoute pour backoffice
    @GetMapping("/admin/all")
    public List<Transaction> getAllTransactionsAdmin() {
        return service.getAllTransactionsAdmin(); // accès direct à toutes les transactions
    }

    //imane pour backoffice get user specific state
    @GetMapping("/admin/user/{userId}")
    public List<Transaction> getTransactionsByUserAdmin(@PathVariable String userId) {
        return service.getTransactionsByUserAdmin(userId);
    }
}







// package com.budgetia.transactionservice.controller;

// import java.time.LocalDate;
// import java.util.List;

// import org.springframework.format.annotation.DateTimeFormat;
// import org.springframework.web.bind.annotation.CrossOrigin;
// import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.bind.annotation.RestController;

// import com.budgetia.transactionservice.dto.CreateTransactionRequest;
// import com.budgetia.transactionservice.model.Transaction;
// import com.budgetia.transactionservice.model.TransactionType;
// import com.budgetia.transactionservice.service.TransactionService;

// @RestController
// @RequestMapping("/api/transactions")
// @CrossOrigin(origins = "http://localhost:65185") // port Flutter Web
// // @CrossOrigin(origins = "*")
// public class TransactionController {

//     private final TransactionService service;

//     public TransactionController(TransactionService service) {
//         this.service = service;
//     }

//     // CREATE
//     // @PostMapping
//     // public Transaction create(@RequestBody Transaction t) {
//     //     return service.create(t);
//     // }

//     //new create
//     @PostMapping
// public Transaction create(@RequestBody CreateTransactionRequest request) {
//     return service.create(request);
// }


//     // READ (filter)
//     // Exemple: /api/transactions?userId=U1&type=EXPENSE&from=2026-01-01&to=2026-01-31
//     @GetMapping
//     public List<Transaction> filter(
//             @RequestParam String userId,
//             @RequestParam(required = false) TransactionType type,
//             @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
//             @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to
//     ) {
//         return service.filter(userId, type, from, to);
//     }

//     // READ by id
//     @GetMapping("/{id}")
//     public Transaction getById(@PathVariable String id) {
//         return service.getById(id);
//     }

//     // UPDATE
//     @PutMapping("/{id}")
//     public Transaction update(@PathVariable String id, @RequestBody Transaction t) {
//         return service.update(id, t);
//     }

//     // DELETE
//     @DeleteMapping("/{id}")
//     public void delete(@PathVariable String id) {
//         service.delete(id);
//     }
// }
