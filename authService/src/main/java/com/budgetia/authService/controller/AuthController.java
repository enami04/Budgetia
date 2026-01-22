package com.budgetia.authService.controller;

import com.budgetia.authService.model.User;
import com.budgetia.authService.service.AuthService;
import com.budgetia.authService.config.JwtUtil;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ Enregistrement d’un utilisateur
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        return ResponseEntity.ok(authService.register(user));
    }

    // ✅ Récupération du profil par Firebase UID
    @GetMapping("/profile/{firebaseUid}")
    public ResponseEntity<User> getProfile(@PathVariable String firebaseUid) {
        return authService.getByFirebaseUid(firebaseUid)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Login : vérifie le token Firebase et génère un JWT
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        String firebaseToken = request.get("firebaseToken");

        try {
            FirebaseToken decodedToken = FirebaseAuth.getInstance().verifyIdToken(firebaseToken);
            String uid = decodedToken.getUid();

            // Générer un JWT basé sur l’UID Firebase
            String jwt = jwtUtil.generateToken(uid);

            return ResponseEntity.ok(Map.of("jwt", jwt));
        } catch (FirebaseAuthException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Firebase token");
        }
    }
}
