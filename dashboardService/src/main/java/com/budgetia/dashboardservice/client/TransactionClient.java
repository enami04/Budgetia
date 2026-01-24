package com.budgetia.dashboardservice.client;



import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class TransactionClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public List<?> getTransactions(String url) {
        return restTemplate.getForObject(url, List.class);
    }
}
