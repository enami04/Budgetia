// package com.budgetia.transactionservice.client;

// import org.springframework.stereotype.Component;
// import org.springframework.web.client.RestTemplate;

// @Component
// public class RecurrenceClient {

//     private final RestTemplate restTemplate = new RestTemplate();

//     public String createRecurrence(String url, Object body) {
//         return restTemplate.postForObject(url, body, String.class);
//     }
// }


package com.transactionservice.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.transactionservice.dto.RecurrenceCreatePayload;
import com.transactionservice.dto.RecurrenceResponse;


@Component
public class RecurrenceClient {

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String RECURRENCE_URL =
            "http://localhost:8082/api/recurrences";

    public String createRecurrence(RecurrenceCreatePayload payload) {
        RecurrenceResponse response =
            restTemplate.postForObject(
                RECURRENCE_URL,
                payload,
                RecurrenceResponse.class
            );
        return response.getId();
    }
}


// @Component
// public class RecurrenceClient {

//     private final RestTemplate restTemplate = new RestTemplate();

//     @Value("${recurrence.service.url}")
//     private String recurrenceServiceUrl;

//     public String createRecurrence(RecurrenceRequest request) {
//         return restTemplate.postForObject(
//             recurrenceServiceUrl,
//             request,
//             String.class
//         );
//     }
// }

