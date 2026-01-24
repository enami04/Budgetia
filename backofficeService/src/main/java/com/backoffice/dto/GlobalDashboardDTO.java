package com.backoffice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GlobalDashboardDTO {
    private Long totalUsers;
    private Double totalIncome;
    private Double totalExpense;
    private Long totalTransactions;
}
