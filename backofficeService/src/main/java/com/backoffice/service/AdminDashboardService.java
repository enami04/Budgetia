package com.backoffice.service;

import com.backoffice.client.AuthServiceClient;
import com.backoffice.client.TransactionServiceClient;
import com.backoffice.dto.GlobalDashboardDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AdminDashboardService {

    private final AuthServiceClient authClient;
    private final TransactionServiceClient transactionClient;

    public AdminDashboardService(AuthServiceClient authClient,
                                 TransactionServiceClient transactionClient) {
        this.authClient = authClient;
        this.transactionClient = transactionClient;
    }

    public GlobalDashboardDTO getGlobalDashboard() {

        List<Map<String, Object>> users = authClient.getAllUsers();
        List<Map<String, Object>> transactions = transactionClient.getAllTransactions();

        double income = 0;
        double expense = 0;

        for (Map<String, Object> t : transactions) {
            String type = (String) t.get("type");
            Double amount = Double.valueOf(t.get("amount").toString());

            if ("INCOME".equals(type)) income += amount;
            if ("EXPENSE".equals(type)) expense += amount;
        }

        return new GlobalDashboardDTO(
                (long) users.size(),
                income,
                expense,
                (long) transactions.size()
        );
    }
}
