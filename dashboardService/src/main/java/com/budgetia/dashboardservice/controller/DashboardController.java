package com.budgetia.dashboardservice.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import com.budgetia.dashboardservice.client.TransactionClient;
import com.budgetia.dashboardservice.dto.CategoryStats;
import com.budgetia.dashboardservice.dto.DashboardSummary;
import com.budgetia.dashboardservice.service.DashboardService;

import com.budgetia.dashboardservice.dto.TrendData;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin("*")
public class DashboardController {

    private final TransactionClient transactionClient;
    private final DashboardService dashboardService;

    @Value("${transaction.service.url}")
    private String transactionServiceUrl;

    public DashboardController(TransactionClient transactionClient, DashboardService dashboardService) {
        this.transactionClient = transactionClient;
        this.dashboardService = dashboardService;
    }

    @GetMapping("/summary")
    public DashboardSummary getSummary(
            @RequestParam String userId,
            @RequestParam String period
    ) {
        String url = transactionServiceUrl + "?userId=" + userId;
        List<Map<String, Object>> transactions =
                (List<Map<String, Object>>) transactionClient.getTransactions(url);

        return dashboardService.computeSummary(transactions, period);
    }
    
    
    
    //STATS
    @GetMapping("/categories")
    public List<CategoryStats> getCategoryStats(@RequestParam String userId) {

        String url = transactionServiceUrl + "?userId=" + userId;
        List<Map<String, Object>> transactions =
            (List<Map<String, Object>>) transactionClient.getTransactions(url);

        return dashboardService.computeCategoryStats(transactions);
    }
    
    
    //TRENDS
    

    @GetMapping("/trends/monthly")
    public List<TrendData> getMonthlyTrends(@RequestParam String userId) {

        String url = transactionServiceUrl + "?userId=" + userId;
        List<Map<String, Object>> transactions =
            (List<Map<String, Object>>) transactionClient.getTransactions(url);

        return dashboardService.computeMonthlyTrends(transactions);
    }


    
    
}

