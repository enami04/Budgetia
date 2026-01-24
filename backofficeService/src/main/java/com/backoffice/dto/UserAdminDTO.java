package com.backoffice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class UserAdminDTO {
    private String id;
    private String email;
    private LocalDateTime createdAt;
}