// package com.backoffice.controller;

// import com.backoffice.dto.LoginRequest;
// import com.backoffice.dto.LoginResponse;
// import com.backoffice.service.AdminAuthService;
// import lombok.RequiredArgsConstructor;
// import org.springframework.web.bind.annotation.*;

// @RestController
// @RequestMapping("/api/admin/auth")
// @RequiredArgsConstructor
// public class AdminAuthController {

//     private final AdminAuthService authService;

//     @PostMapping("/login")
//     public LoginResponse login(@RequestBody LoginRequest request) {
//         String token = authService.login(request.getEmail(), request.getPassword());
//         return new LoginResponse(token);
//     }

//     @RestController
// public class TestController {

//     @GetMapping("/ping")
//     public String ping() {
//         return "BACKOFFICE OK";
//     }
// }

// }

package com.backoffice.controller;

import com.backoffice.dto.LoginRequest;
import com.backoffice.dto.LoginResponse;
import com.backoffice.service.AdminAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/auth")
@RequiredArgsConstructor
public class AdminAuthController {

    private final AdminAuthService authService;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        String token = authService.login(
                request.getEmail(),
                request.getPassword()
        );
        return new LoginResponse(token);
    }
}

