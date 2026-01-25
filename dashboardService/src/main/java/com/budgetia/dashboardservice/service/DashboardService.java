package com.budgetia.dashboardservice.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.budgetia.dashboardservice.dto.CategoryStats;
import com.budgetia.dashboardservice.dto.DashboardSummary;

@Service
public class DashboardService {

    // =====================================================
    // SUMMARY
    // revenus / dépenses / solde
    // AVEC filtre par mois
    // =====================================================
    public DashboardSummary computeSummary(
            List<Map<String, Object>> transactions,
            int month
    ) {

        List<Map<String, Object>> filtered =
                filterByMonth(transactions, month);

        double income = filtered.stream()
                .filter(t -> "INCOME".equals(t.get("type")))
                .mapToDouble(t -> ((Number) t.get("amount")).doubleValue())
                .sum();

        double expense = filtered.stream()
                .filter(t -> "EXPENSE".equals(t.get("type")))
                .mapToDouble(t -> ((Number) t.get("amount")).doubleValue())
                .sum();

        DashboardSummary summary = new DashboardSummary();
        summary.setTotalIncome(income);
        summary.setTotalExpense(expense);
        summary.setBalance(income - expense);

        return summary;
    }

    // =====================================================
    // CATEGORY STATS
    // AVEC filtre par mois
    // =====================================================
    public List<CategoryStats> computeCategoryStats(
            List<Map<String, Object>> transactions,
            int month
    ) {

        List<Map<String, Object>> filtered =
                filterByMonth(transactions, month);

        Map<String, Double> totals = filtered.stream()
                .filter(t -> "EXPENSE".equals(t.get("type")))
                .collect(Collectors.groupingBy(
                        t -> (String) t.get("category"),
                        Collectors.summingDouble(
                                t -> ((Number) t.get("amount")).doubleValue()
                        )
                ));

        double global = totals.values()
                .stream()
                .mapToDouble(Double::doubleValue)
                .sum();

        return totals.entrySet()
                .stream()
                .map(e -> {
                    CategoryStats cs = new CategoryStats();
                    cs.setCategory(e.getKey());
                    cs.setTotalAmount(e.getValue());
                    cs.setPercentage(
                            global == 0
                                    ? 0.0
                                    : (e.getValue() * 100 / global)
                    );
                    return cs;
                })
                .toList();
    }

    // =====================================================
    // MONTHLY TRENDS
    // ❌ PAS DE FILTRE (volontaire)
    // =====================================================
    // public List<TrendData> computeMonthlyTrends(
    //         List<Map<String, Object>> transactions
    // ) {

    //     Map<String, List<Map<String, Object>>> grouped =
    //             transactions.stream()
    //                     .collect(Collectors.groupingBy(t -> {
    //                         String dateStr =
    //                                 t.get("date").toString().substring(0, 10);
    //                         LocalDate date = LocalDate.parse(dateStr);
    //                         return date.getMonth()
    //                                 .getDisplayName(
    //                                         TextStyle.SHORT,
    //                                         Locale.ENGLISH
    //                                 );
    //                     }));

    //     List<TrendData> trends = new ArrayList<>();

    //     grouped.forEach((monthLabel, txs) -> {

    //         double income = txs.stream()
    //                 .filter(t -> "INCOME".equals(t.get("type")))
    //                 .mapToDouble(t -> ((Number) t.get("amount")).doubleValue())
    //                 .sum();

    //         double expense = txs.stream()
    //                 .filter(t -> "EXPENSE".equals(t.get("type")))
    //                 .mapToDouble(t -> ((Number) t.get("amount")).doubleValue())
    //                 .sum();

    //         TrendData td = new TrendData();
    //         td.setPeriodLabel(monthLabel);
    //         td.setIncome(income);
    //         td.setExpense(expense);

    //         trends.add(td);
    //     });

    //     return trends;
    // }

    // =====================================================
    // UTILITAIRE : filtre par mois
    // =====================================================
    private List<Map<String, Object>> filterByMonth(
            List<Map<String, Object>> transactions,
            int month
    ) {

        return transactions.stream()
                .filter(t -> {
                    String dateStr =
                            t.get("date").toString().substring(0, 10);
                    LocalDate date = LocalDate.parse(dateStr);
                    return date.getMonthValue() == month;
                })
                .toList();
    }
}









// package com.budgetia.dashboardservice.service;

// import java.time.LocalDate;
// import java.time.format.TextStyle;
// import java.util.ArrayList;
// import java.util.List;
// import java.util.Locale;
// import java.util.Map;
// import java.util.stream.Collectors;

// import org.springframework.stereotype.Service;

// import com.budgetia.dashboardservice.dto.CategoryStats;
// import com.budgetia.dashboardservice.dto.DashboardSummary;
// import com.budgetia.dashboardservice.dto.TrendData;

// @Service
// public class DashboardService {

//     // =====================================================
//     // SUMMARY (revenus / dépenses / solde)
//     // AVEC filtre par mois
//     // =====================================================
//     public DashboardSummary computeSummary(
//             List<Map<String, Object>> transactions,
//             String period,
//             Integer month
//     ) {

//         List<Map<String, Object>> filtered =
//                 filterByMonth(transactions, month);

//         double income = filtered.stream()
//                 .filter(t -> "INCOME".equals(t.get("type")))
//                 .mapToDouble(t -> ((Number) t.get("amount")).doubleValue())
//                 .sum();

//         double expense = filtered.stream()
//                 .filter(t -> "EXPENSE".equals(t.get("type")))
//                 .mapToDouble(t -> ((Number) t.get("amount")).doubleValue())
//                 .sum();

//         DashboardSummary summary = new DashboardSummary();
//         summary.setTotalIncome(income);
//         summary.setTotalExpense(expense);
//         summary.setBalance(income - expense);
//         summary.setPeriod(period);

//         return summary;
//     }

//     // =====================================================
//     // CATEGORY STATS
//     // AVEC filtre par mois
//     // =====================================================
//     public List<CategoryStats> computeCategoryStats(
//             List<Map<String, Object>> transactions,
//             Integer month
//     ) {

//         List<Map<String, Object>> filtered =
//                 filterByMonth(transactions, month);

//         Map<String, Double> totals = filtered.stream()
//                 .filter(t -> "EXPENSE".equals(t.get("type")))
//                 .collect(Collectors.groupingBy(
//                         t -> (String) t.get("category"),
//                         Collectors.summingDouble(
//                                 t -> ((Number) t.get("amount")).doubleValue()
//                         )
//                 ));

//         double global = totals.values()
//                 .stream()
//                 .mapToDouble(Double::doubleValue)
//                 .sum();

//         return totals.entrySet()
//                 .stream()
//                 .map(e -> {
//                     CategoryStats cs = new CategoryStats();
//                     cs.setCategory(e.getKey());
//                     cs.setTotalAmount(e.getValue());
//                     cs.setPercentage(
//                             global == 0
//                                     ? 0.0
//                                     : (e.getValue() * 100 / global)
//                     );
//                     return cs;
//                 })
//                 .toList();
//     }

//     // =====================================================
//     // MONTHLY TRENDS
//     // ❌ PAS DE FILTRE (volontaire)
//     // =====================================================
//     public List<TrendData> computeMonthlyTrends(
//             List<Map<String, Object>> transactions
//     ) {

//         Map<String, List<Map<String, Object>>> grouped =
//                 transactions.stream()
//                         .collect(Collectors.groupingBy(t -> {
//                             String dateStr =
//                                     t.get("date").toString().substring(0, 10);
//                             LocalDate date = LocalDate.parse(dateStr);
//                             return date.getMonth()
//                                     .getDisplayName(
//                                             TextStyle.SHORT,
//                                             Locale.ENGLISH
//                                     );
//                         }));

//         List<TrendData> trends = new ArrayList<>();

//         grouped.forEach((month, txs) -> {

//             double income = txs.stream()
//                     .filter(t -> "INCOME".equals(t.get("type")))
//                     .mapToDouble(t -> ((Number) t.get("amount")).doubleValue())
//                     .sum();

//             double expense = txs.stream()
//                     .filter(t -> "EXPENSE".equals(t.get("type")))
//                     .mapToDouble(t -> ((Number) t.get("amount")).doubleValue())
//                     .sum();

//             TrendData td = new TrendData();
//             td.setPeriodLabel(month);
//             td.setIncome(income);
//             td.setExpense(expense);

//             trends.add(td);
//         });

//         return trends;
//     }

//     // =====================================================
//     // UTILITAIRE : filtre par mois
//     // =====================================================
//     private List<Map<String, Object>> filterByMonth(
//             List<Map<String, Object>> transactions,
//             Integer month
//     ) {
//         if (month == null) {
//             return transactions;
//         }

//         return transactions.stream()
//                 .filter(t -> {
//                     String dateStr =
//                             t.get("date").toString().substring(0, 10);
//                     LocalDate date = LocalDate.parse(dateStr);
//                     return date.getMonthValue() == month;
//                 })
//                 .toList();
//     }
// }






