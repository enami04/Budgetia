package com.budgetia.transactionservice.dto;

import java.time.LocalDate;

import com.budgetia.transactionservice.model.TransactionType;
// import com.budgetia.transactionservice.dto.enums.DayOfWeekDTO;
// import com.budgetia.transactionservice.dto.enums.FrequencyDTO;

public class CreateTransactionRequest {

    private String userId;
    private TransactionType type;
    private Double amount;
    private LocalDate date;
    private String category;
    private String description;

    private Boolean isRecurrent;
    private RecurrenceRequest recurrence;

    // getters & setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public TransactionType getType() { return type; }
    public void setType(TransactionType type) { this.type = type; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Boolean getIsRecurrent() { return isRecurrent; }
    public void setIsRecurrent(Boolean isRecurrent) { this.isRecurrent = isRecurrent; }

    public RecurrenceRequest getRecurrence() { return recurrence; }
    public void setRecurrence(RecurrenceRequest recurrence) { this.recurrence = recurrence; }
}
