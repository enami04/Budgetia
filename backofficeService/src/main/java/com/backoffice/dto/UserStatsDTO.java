package com.backoffice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserStatsDTO {
    private Long incomeCount;
    private Long expenseCount;
    private Double totalIncome;
    private Double totalExpense;
}
