package com.backoffice.controller;
//imane ajoute pour backoffice
import com.backoffice.dto.GlobalDashboardDTO;
import com.backoffice.service.AdminDashboardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/dashboard")
public class AdminDashboardController {

    private final AdminDashboardService service;

    public AdminDashboardController(AdminDashboardService service) {
        this.service = service;
    }

    @GetMapping("/global")
    public GlobalDashboardDTO getDashboard() {
        return service.getGlobalDashboard();
    }
}
