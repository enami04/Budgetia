package com.budgetia.dashboardservice.client;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class TransactionClient {

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String TRANSACTION_URL =
            "http://localhost:8080/api/transactions";

    public List<Map<String, Object>> getTransactions(String jwt) {

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", jwt);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<List> response = restTemplate.exchange(
                TRANSACTION_URL,
                HttpMethod.GET,
                entity,
                List.class
        );

        return response.getBody();
    }
}









// package com.budgetia.dashboardservice.client;



// import java.util.List;

// import org.springframework.stereotype.Component;
// import org.springframework.web.client.RestTemplate;

// @Component
// public class TransactionClient {

//     private final RestTemplate restTemplate = new RestTemplate();

//     public List<?> getTransactions(String url) {
//         return restTemplate.getForObject(url, List.class);
//     }
// }
