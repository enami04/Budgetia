package com.backoffice.service;

import com.backoffice.client.AuthServiceClient;
import com.backoffice.client.TransactionServiceClient;
import com.backoffice.dto.UserAdminDTO;
import com.backoffice.dto.UserStatsDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AdminUserService {

    private final AuthServiceClient authClient;
    private final TransactionServiceClient transactionClient;

    public AdminUserService(AuthServiceClient authClient,
                            TransactionServiceClient transactionClient) {
        this.authClient = authClient;
        this.transactionClient = transactionClient;
    }

    public List<UserAdminDTO> getAllUsers() {

        List<Map<String, Object>> users = authClient.getAllUsers();

        return users.stream()
                .map(u -> new UserAdminDTO(
                        u.get("_id").toString(),
                        u.get("email").toString(),
                        LocalDateTime.parse(u.get("createdAt").toString().substring(0, 19))
                ))
                .collect(Collectors.toList());
    }

    public UserStatsDTO getUserStats(String userId) {

        List<Map<String, Object>> transactions =
                transactionClient.getTransactionsByUser(userId);

        long incomeCount = 0;
        long expenseCount = 0;
        double incomeTotal = 0;
        double expenseTotal = 0;

        for (Map<String, Object> t : transactions) {
            String type = (String) t.get("type");
            Double amount = Double.valueOf(t.get("amount").toString());

            if ("INCOME".equals(type)) {
                incomeCount++;
                incomeTotal += amount;
            } else if ("EXPENSE".equals(type)) {
                expenseCount++;
                expenseTotal += amount;
            }
        }

        return new UserStatsDTO(
                incomeCount,
                expenseCount,
                incomeTotal,
                expenseTotal
        );
    }
}
