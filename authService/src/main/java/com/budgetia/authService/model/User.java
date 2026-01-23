package com.budgetia.authService.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document(collection = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    private String id;
    private String firebaseUid;
    private String email;
    private String displayName;
    private String currency;
    private Date createdAt;
    private String role; // USER ou ADMIN
}
