package com.transactionservice.service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.transactionservice.client.RecurrenceClient;
import com.transactionservice.dto.CreateTransactionRequest;
import com.transactionservice.dto.RecurrenceCreatePayload;
import com.transactionservice.model.Transaction;
import com.transactionservice.model.TransactionType;
import com.transactionservice.repository.TransactionRepository;

@Service
public class TransactionService {

    private final TransactionRepository repo;
    private final RecurrenceClient recurrenceClient;

    public TransactionService(
            TransactionRepository repo,
            RecurrenceClient recurrenceClient
    ) {
        this.repo = repo;
        this.recurrenceClient = recurrenceClient;
    }

    // =========================================================
    // CREATE (userId imposé par JWT)
    // =========================================================
    public Transaction create(CreateTransactionRequest req, String userId) {

        String recurrenceId = null;

        if (Boolean.TRUE.equals(req.getIsRecurrent())) {

            RecurrenceCreatePayload payload = new RecurrenceCreatePayload();
            payload.userId = userId; // 🔐 depuis JWT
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
        t.setId(null);
        t.setUserId(userId); // 🔐 jamais depuis le client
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

    // =========================================================
    // READ (FILTER)
    // =========================================================
    public List<Transaction> filter(
            String userId,
            TransactionType type,
            LocalDate from,
            LocalDate to
    ) {
        if (type != null && from != null && to != null) {
            return repo.findByUserIdAndTypeAndDateBetween(
                    userId,
                    type,
                    from,
                    to
            );
        }

        if (from != null && to != null) {
            return repo.findByUserIdAndDateBetween(
                    userId,
                    from,
                    to
            );
        }

        if (type != null) {
            return repo.findByUserIdAndType(userId, type);
        }

        return repo.findByUserId(userId);
    }

    // =========================================================
    // READ BY ID (sécurisé)
    // =========================================================
    public Transaction getById(String id, String userId) {
        Transaction t = repo.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Transaction not found"
                        )
                );

        if (!t.getUserId().equals(userId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Access denied"
            );
        }

        return t;
    }

    // =========================================================
    // UPDATE (sécurisé)
    // =========================================================
    public Transaction update(String id, Transaction updated, String userId) {

        Transaction old = repo.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Transaction not found"
                        )
                );

        if (!old.getUserId().equals(userId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Access denied"
            );
        }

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

    // =========================================================
    // DELETE (sécurisé)
    // =========================================================
    public void delete(String id, String userId) {

        Transaction t = repo.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Transaction not found"
                        )
                );

        if (!t.getUserId().equals(userId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Access denied"
            );
        }

        repo.deleteById(id);
    }

    //imane ajoute pour backoffice (get all trnasac)
public List<Transaction> getAllTransactionsAdmin() {
    return repo.findAll();
}
}









// package com.transactionservice.service;

// import java.time.LocalDate;
// import java.util.Date;
// import java.util.List;

// import org.springframework.http.HttpStatus;
// import org.springframework.stereotype.Service;
// import org.springframework.web.server.ResponseStatusException;

// import com.transactionservice.client.RecurrenceClient;
// import com.transactionservice.dto.CreateTransactionRequest;
// import com.transactionservice.dto.RecurrenceCreatePayload;
// import com.transactionservice.model.Transaction;
// import com.transactionservice.model.TransactionType;
// import com.transactionservice.repository.TransactionRepository;

// @Service
// public class TransactionService {

//     private final TransactionRepository transactionRepository;
//     private final RecurrenceClient recurrenceClient;

//     public TransactionService(TransactionRepository transactionRepository,
//                               RecurrenceClient recurrenceClient) {
//         this.transactionRepository = transactionRepository;
//         this.recurrenceClient = recurrenceClient;
//     }

//     // =========================================================
//     // CREATE (userId imposé par JWT)
//     // =========================================================
//     public Transaction create(CreateTransactionRequest request, String userId) {

//         String recurrenceId = null;

//         // =========================
//         // Gestion récurrence
//         // =========================
//         if (Boolean.TRUE.equals(request.getIsRecurrent())) {

//             if (request.getRecurrence() == null) {
//                 throw new ResponseStatusException(
//                         HttpStatus.BAD_REQUEST,
//                         "Recurrence data is required when isRecurrent=true"
//                 );
//             }

//             RecurrenceCreatePayload payload = new RecurrenceCreatePayload();
//             payload.userId = userId;
//             payload.type = request.getType().name();
//             payload.amount = request.getAmount();
//             payload.category = request.getCategory();
//             payload.frequency = request.getRecurrence().getFrequency().name();
//             payload.startDate = request.getRecurrence().getStartDate();
//             payload.endDate = request.getRecurrence().getEndDate();
//             payload.occurrencesCount = request.getRecurrence().getOccurrencesCount();
//             payload.dayOfMonth = request.getRecurrence().getDayOfMonth();
//             payload.dayOfWeek = request.getRecurrence().getDayOfWeek() != null
//                     ? request.getRecurrence().getDayOfWeek().name()
//                     : null;

//             recurrenceId = recurrenceClient.createRecurrence(payload);
//         }

//         // =========================
//         // Création transaction
//         // =========================
//         Transaction transaction = new Transaction();
//         transaction.setId(null);
//         transaction.setUserId(userId); // 🔐 jamais depuis le client
//         transaction.setType(request.getType());
//         transaction.setAmount(request.getAmount());
//         transaction.setDate(request.getDate());
//         transaction.setCategory(request.getCategory());
//         transaction.setDescription(request.getDescription());
//         transaction.setIsRecurrent(Boolean.TRUE.equals(request.getIsRecurrent()));
//         transaction.setRecurrenceId(recurrenceId);
//         transaction.setCreatedAt(new Date());

//         return transactionRepository.save(transaction);
//     }

//     // =========================================================
//     // READ (FILTER)
//     // =========================================================
//     public List<Transaction> filter(
//             String userId,
//             TransactionType type,
//             LocalDate from,
//             LocalDate to
//     ) {
//         if (type != null && from != null && to != null) {
//             return transactionRepository
//                     .findByUserIdAndTypeAndDateBetween(userId, type, from, to);
//         }

//         if (from != null && to != null) {
//             return transactionRepository
//                     .findByUserIdAndDateBetween(userId, from, to);
//         }

//         if (type != null) {
//             return transactionRepository
//                     .findByUserIdAndType(userId, type);
//         }

//         return transactionRepository.findByUserId(userId);
//     }

//     // =========================================================
//     // READ BY ID (sécurisé)
//     // =========================================================
//     public Transaction getById(String id, String userId) {
//         Transaction transaction = transactionRepository.findById(id)
//                 .orElseThrow(() -> new ResponseStatusException(
//                         HttpStatus.NOT_FOUND,
//                         "Transaction not found"
//                 ));

//         if (!transaction.getUserId().equals(userId)) {
//             throw new ResponseStatusException(
//                     HttpStatus.FORBIDDEN,
//                     "Access denied"
//             );
//         }

//         return transaction;
//     }

//     // =========================================================
//     // UPDATE (sécurisé)
//     // =========================================================
//     public Transaction update(String id, Transaction updated, String userId) {

//         Transaction existing = transactionRepository.findById(id)
//                 .orElseThrow(() -> new ResponseStatusException(
//                         HttpStatus.NOT_FOUND,
//                         "Transaction not found"
//                 ));

//         if (!existing.getUserId().equals(userId)) {
//             throw new ResponseStatusException(
//                     HttpStatus.FORBIDDEN,
//                     "Access denied"
//             );
//         }

//         existing.setType(updated.getType());
//         existing.setAmount(updated.getAmount());
//         existing.setDate(updated.getDate());
//         existing.setCategory(updated.getCategory());
//         existing.setDescription(updated.getDescription());
//         existing.setIsRecurrent(Boolean.TRUE.equals(updated.getIsRecurrent()));

//         if (Boolean.TRUE.equals(updated.getIsRecurrent())) {
//             existing.setRecurrenceId(updated.getRecurrenceId());
//         } else {
//             existing.setRecurrenceId(null);
//         }

//         return transactionRepository.save(existing);
//     }

//     // =========================================================
//     // DELETE (sécurisé)
//     // =========================================================
//     public void delete(String id, String userId) {

//         Transaction transaction = transactionRepository.findById(id)
//                 .orElseThrow(() -> new ResponseStatusException(
//                         HttpStatus.NOT_FOUND,
//                         "Transaction not found"
//                 ));

//         if (!transaction.getUserId().equals(userId)) {
//             throw new ResponseStatusException(
//                     HttpStatus.FORBIDDEN,
//                     "Access denied"
//             );
//         }

//         transactionRepository.deleteById(id);
//     }
// }


//  package com.budgetia.transactionservice.service;

// import java.time.LocalDate;
// import java.util.Date;
// import java.util.List;

// import org.springframework.stereotype.Service;

// import com.budgetia.transactionservice.client.RecurrenceClient;
// import com.budgetia.transactionservice.dto.CreateTransactionRequest;
// import com.budgetia.transactionservice.dto.RecurrenceCreatePayload;
// import com.budgetia.transactionservice.model.Transaction;
// import com.budgetia.transactionservice.model.TransactionType;
// import com.budgetia.transactionservice.repository.TransactionRepository;

// @Service
// public class TransactionService {

//     private final TransactionRepository repo;
//     private final RecurrenceClient recurrenceClient;

//     public TransactionService(TransactionRepository repo, RecurrenceClient recurrenceClient) {
//         this.repo = repo;
//         this.recurrenceClient = recurrenceClient;
//     }

//     // public Transaction create(Transaction t) {
//     //     t.setId(null);                 // sécurité
//     //     t.setCreatedAt(new Date());    // auto
//     //     if (t.getIsRecurrent() == null) t.setIsRecurrent(false);
//     //     if (!Boolean.TRUE.equals(t.getIsRecurrent())) t.setRecurrenceId(null);
//     //     return repo.save(t);
//     // }

//     //NEW CREATE
//     public Transaction create(CreateTransactionRequest req) {

//     String recurrenceId = null;

//     if (Boolean.TRUE.equals(req.getIsRecurrent())) {

//         RecurrenceCreatePayload payload = new RecurrenceCreatePayload();
//         payload.userId = req.getUserId();
//         payload.type = req.getType().name();
//         payload.amount = req.getAmount();
//         payload.category = req.getCategory();

//         payload.frequency = req.getRecurrence().getFrequency().name();
//         payload.startDate = req.getRecurrence().getStartDate();
//         payload.endDate = req.getRecurrence().getEndDate();
//         payload.occurrencesCount = req.getRecurrence().getOccurrencesCount();
//         payload.dayOfMonth = req.getRecurrence().getDayOfMonth();
//         payload.dayOfWeek = req.getRecurrence().getDayOfWeek() != null
//                 ? req.getRecurrence().getDayOfWeek().name()
//                 : null;

        

//         recurrenceId = recurrenceClient.createRecurrence(payload);

//     }

//     Transaction t = new Transaction();
//     t.setUserId(req.getUserId());
//     t.setType(req.getType());
//     t.setAmount(req.getAmount());
//     t.setDate(req.getDate());
//     t.setCategory(req.getCategory());
//     t.setDescription(req.getDescription());
//     t.setIsRecurrent(req.getIsRecurrent());
//     t.setRecurrenceId(recurrenceId);
//     t.setCreatedAt(new Date());

//     return repo.save(t);
// }


//     public List<Transaction> getAllByUser(String userId) {
//         return repo.findByUserId(userId);
//     }

//     public List<Transaction> filter(String userId, TransactionType type, LocalDate from, LocalDate to) {
//         if (type != null && from != null && to != null) {
//             return repo.findByUserIdAndTypeAndDateBetween(userId, type, from, to);
//         }
//         if (from != null && to != null) {
//             return repo.findByUserIdAndDateBetween(userId, from, to);
//         }
//         if (type != null) {
//             return repo.findByUserIdAndType(userId, type);
//         }
//         return repo.findByUserId(userId);
//     }

//     public Transaction getById(String id) {
//         return repo.findById(id).orElse(null);
//     }

//     public Transaction update(String id, Transaction updated) {
//         Transaction old = repo.findById(id).orElse(null);
//         if (old == null) return null;

//         old.setUserId(updated.getUserId());
//         old.setType(updated.getType());
//         old.setAmount(updated.getAmount());
//         old.setDate(updated.getDate());
//         old.setCategory(updated.getCategory());
//         old.setDescription(updated.getDescription());
//         old.setIsRecurrent(updated.getIsRecurrent());

//         if (Boolean.TRUE.equals(updated.getIsRecurrent())) {
//             old.setRecurrenceId(updated.getRecurrenceId());
//         } else {
//             old.setRecurrenceId(null);
//         }

//         return repo.save(old);
//     }

//     public void delete(String id) {
//         repo.deleteById(id);
//     }
// }

// 