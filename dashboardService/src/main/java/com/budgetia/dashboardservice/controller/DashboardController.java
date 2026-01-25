package com.budgetia.dashboardservice.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.budgetia.dashboardservice.client.TransactionClient;
import com.budgetia.dashboardservice.dto.CategoryStats;
import com.budgetia.dashboardservice.dto.DashboardSummary;
import com.budgetia.dashboardservice.dto.TrendData;
import com.budgetia.dashboardservice.service.DashboardService;


@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final TransactionClient transactionClient;
    private final DashboardService dashboardService;

    public DashboardController(
            TransactionClient transactionClient,
            DashboardService dashboardService
    ) {
        this.transactionClient = transactionClient;
        this.dashboardService = dashboardService;
    }

    // ===============================
    // SUMMARY (filtré par mois)
    // ===============================
    @GetMapping("/summary")
    public ResponseEntity<DashboardSummary> getSummary(
            @RequestParam int month,
            @RequestHeader("Authorization") String authHeader
    ) {

        List<Map<String, Object>> transactions =
                transactionClient.getTransactions(authHeader);

        return ResponseEntity.ok(
                dashboardService.computeSummary(transactions, month)
        );
    }

    // ===============================
    // CATEGORY STATS
    // ===============================
    @GetMapping("/categories")
    public ResponseEntity<List<CategoryStats>> getCategoryStats(
            @RequestParam int month,
            @RequestHeader("Authorization") String authHeader
    ) {

        List<Map<String, Object>> transactions =
                transactionClient.getTransactions(authHeader);

        return ResponseEntity.ok(
                dashboardService.computeCategoryStats(transactions, month)
        );
    }

    // ===============================
    // MONTHLY TRENDS (GLOBAL)
    // ===============================
    // @GetMapping("/trends/monthly")
    // public ResponseEntity<List<TrendData>> getMonthlyTrends(
    //         @RequestHeader("Authorization") String authHeader
    // ) {

    //     List<Map<String, Object>> transactions =
    //             transactionClient.getTransactions(authHeader);

    //     return ResponseEntity.ok(
    //             dashboardService.computeMonthlyTrends(transactions)
    //     );
    // }
}


// @RestController
// @RequestMapping("/api/dashboard")
// public class DashboardController {

//     private final TransactionClient transactionClient;
//     private final DashboardService dashboardService;

//     public DashboardController(
//             TransactionClient transactionClient,
//             DashboardService dashboardService
//     ) {
//         this.transactionClient = transactionClient;
//         this.dashboardService = dashboardService;
//     }

//     // =====================================================
//     // SUMMARY (filtré par mois)
//     // =====================================================
//     @GetMapping("/summary")
//     public ResponseEntity<DashboardSummary> getSummary(
//             @RequestParam int month,
//             Authentication authentication
//     ) {
//         if (authentication == null) {
//             return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
//         }

//         String userId = (String) authentication.getPrincipal();

//         List<Map<String, Object>> transactions =
//                 transactionClient.getTransactions(userId);

//         return ResponseEntity.ok(
//                 dashboardService.computeSummary(transactions, month)
//         );
//     }

//     // =====================================================
//     // CATEGORY STATS (filtré par mois)
//     // =====================================================
//     @GetMapping("/categories")
//     public ResponseEntity<List<CategoryStats>> getCategoryStats(
//             @RequestParam int month,
//             Authentication authentication
//     ) {
//         if (authentication == null) {
//             return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
//         }

//         String userId = (String) authentication.getPrincipal();

//         List<Map<String, Object>> transactions =
//                 transactionClient.getTransactions(userId);

//         return ResponseEntity.ok(
//                 dashboardService.computeCategoryStats(transactions, month)
//         );
//     }

//     // =====================================================
//     // MONTHLY TRENDS (GLOBAL)
//     // =====================================================
//     @GetMapping("/trends/monthly")
//     public ResponseEntity<List<TrendData>> getMonthlyTrends(
//             Authentication authentication
//     ) {
//         if (authentication == null) {
//             return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
//         }

//         String userId = (String) authentication.getPrincipal();

//         List<Map<String, Object>> transactions =
//                 transactionClient.getTransactions(userId);

//         return ResponseEntity.ok(
//                 dashboardService.computeMonthlyTrends(transactions)
//         );
//     }
// }







