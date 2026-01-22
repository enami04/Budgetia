package com.budgetia.transactionservice.dto;

import java.time.LocalDate;

public class RecurrenceCreatePayload {

    public String userId;
    public String type;
    public Double amount;
    public String category;

    public String frequency;
    public LocalDate startDate;
    public LocalDate endDate;
    public Integer occurrencesCount;
    public Integer dayOfMonth;
    public String dayOfWeek;
}

