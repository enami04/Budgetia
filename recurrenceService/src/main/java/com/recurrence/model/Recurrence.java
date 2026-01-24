package com.recurrence.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.Date;

@Document(collection = "recurrences")
public class Recurrence {

    @Id
    private String id;

    private String userId;

    private RecurrenceType type; // INCOME | EXPENSE

    private Double amount;

    private String category;

    private Frequency frequency; // DAY | WEEK | MONTH | YEAR

    private LocalDate startDate;
    private LocalDate endDate; // nullable

    private Integer occurrencesCount; // nullable

    private Integer dayOfMonth; // nullable

    private DayOfWeek dayOfWeek; // nullable

    private Boolean active = true;

    private Date createdAt = new Date();

     // getters & setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public RecurrenceType getType() { return type; }
    public void setType(RecurrenceType type) { this.type = type; }
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Frequency getFrequency() { return frequency; }
    public void setFrequency(Frequency frequency) { this.frequency = frequency; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public Integer getOccurrencesCount() { return occurrencesCount; }
    public void setOccurrencesCount(Integer occurrencesCount) { this.occurrencesCount = occurrencesCount; }
    public Integer getDayOfMonth() { return dayOfMonth; }
    public void setDayOfMonth(Integer dayOfMonth) { this.dayOfMonth = dayOfMonth; }
    public DayOfWeek getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(DayOfWeek dayOfWeek) { this.dayOfWeek = dayOfWeek; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}


