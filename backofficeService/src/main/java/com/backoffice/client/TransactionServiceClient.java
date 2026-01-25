package com.backoffice.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Component
public class TransactionServiceClient {

    private final RestTemplate restTemplate;

    public TransactionServiceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }


    public List<Map<String, Object>> getAllTransactions() {
        return restTemplate.getForObject(
                "http://localhost:8083/api/transactions/admin/all",
                List.class
        );
    }


    public List<Map<String, Object>> getTransactionsByUser(String userId) {
        return restTemplate.getForObject(
                //"http://localhost:8083/api/transactions?userId=" + userId,
                //"http://localhost:8083/api/transactions/user/" + userId,
                "http://localhost:8083/api/transactions/admin/user/" + userId,

                List.class
        );
    }
}


