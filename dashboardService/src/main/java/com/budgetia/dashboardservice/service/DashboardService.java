package com.budgetia.dashboardservice.service;



import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.budgetia.dashboardservice.dto.CategoryStats;
import com.budgetia.dashboardservice.dto.DashboardSummary;


import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.*;
import java.util.stream.Collectors;

import com.budgetia.dashboardservice.dto.TrendData;

@Service
public class DashboardService {

    public DashboardSummary computeSummary(List<Map<String, Object>> transactions, String period) {

        double income = transactions.stream()
                .filter(t -> "INCOME".equals(t.get("type")))
                .mapToDouble(t -> ((Number) t.get("amount")).doubleValue())
                .sum();

        double expense = transactions.stream()
                .filter(t -> "EXPENSE".equals(t.get("type")))
                .mapToDouble(t -> ((Number) t.get("amount")).doubleValue())
                .sum();

        DashboardSummary summary = new DashboardSummary();
        summary.setTotalIncome(income);
        summary.setTotalExpense(expense);
        summary.setBalance(income - expense);
        summary.setPeriod(period);

        return summary;
    }
    
    //STATS
    public List<CategoryStats> computeCategoryStats(List<Map<String, Object>> transactions) {

        Map<String, Double> totals = transactions.stream()
            .filter(t -> "EXPENSE".equals(t.get("type")))
            .collect(Collectors.groupingBy(
                t -> (String) t.get("category"),
                Collectors.summingDouble(t -> ((Number) t.get("amount")).doubleValue())
            ));

        double global = totals.values().stream().mapToDouble(Double::doubleValue).sum();

        return totals.entrySet().stream().map(e -> {
            CategoryStats cs = new CategoryStats();
            cs.setCategory(e.getKey());
            cs.setTotalAmount(e.getValue());
            cs.setPercentage(global == 0 ? 0.0 : (e.getValue() * 100 / global));
            return cs;
        }).toList();
    }
    
    //TRENDDATA
   

    public List<TrendData> computeMonthlyTrends(List<Map<String, Object>> transactions) {

        Map<String, List<Map<String, Object>>> grouped = transactions.stream()
            .collect(Collectors.groupingBy(t -> {
                String dateStr = t.get("date").toString().substring(0, 10);
                LocalDate date = LocalDate.parse(dateStr);
                return date.getMonth()
                        .getDisplayName(TextStyle.SHORT, Locale.ENGLISH);
            }));

        List<TrendData> trends = new ArrayList<>();

        for (String month : grouped.keySet()) {

            double income = grouped.get(month).stream()
                .filter(t -> "INCOME".equals(t.get("type")))
                .mapToDouble(t -> ((Number) t.get("amount")).doubleValue())
                .sum();

            double expense = grouped.get(month).stream()
                .filter(t -> "EXPENSE".equals(t.get("type")))
                .mapToDouble(t -> ((Number) t.get("amount")).doubleValue())
                .sum();

            TrendData td = new TrendData();
            td.setPeriodLabel(month);
            td.setIncome(income);
            td.setExpense(expense);

            trends.add(td);
        }

        return trends;
    }


}
