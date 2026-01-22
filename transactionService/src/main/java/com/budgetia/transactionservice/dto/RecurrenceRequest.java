package com.budgetia.transactionservice.dto;

import java.time.LocalDate;

import com.budgetia.transactionservice.dto.enums.DayOfWeekDTO;
import com.budgetia.transactionservice.dto.enums.FrequencyDTO;
public class RecurrenceRequest {
private FrequencyDTO frequency;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer occurrencesCount;
    private Integer dayOfMonth;
    private DayOfWeekDTO dayOfWeek;

    // getters & setters
    public FrequencyDTO getFrequency() { return frequency; }
    public void setFrequency(FrequencyDTO frequency) { this.frequency = frequency; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public Integer getOccurrencesCount() { return occurrencesCount; }
    public void setOccurrencesCount(Integer occurrencesCount) { this.occurrencesCount = occurrencesCount; }

    public Integer getDayOfMonth() { return dayOfMonth; }
    public void setDayOfMonth(Integer dayOfMonth) { this.dayOfMonth = dayOfMonth; }

    public DayOfWeekDTO getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(DayOfWeekDTO dayOfWeek) { this.dayOfWeek = dayOfWeek; }

}
