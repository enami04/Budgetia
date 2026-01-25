package com.backoffice.controller;

import com.backoffice.dto.UserAdminDTO;
import com.backoffice.dto.UserStatsDTO;
import com.backoffice.service.AdminUserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    private final AdminUserService service;

    public AdminUserController(AdminUserService service) {
        this.service = service;
    }

    @GetMapping("/all")
    public List<UserAdminDTO> getAllUsers() {
        return service.getAllUsers();
    }

    @GetMapping("/{userId}/stats")
    public UserStatsDTO getUserStats(@PathVariable String userId) {
        return service.getUserStats(userId);
    }
}
