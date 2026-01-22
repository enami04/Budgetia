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
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ Enregistrement manuel d’un utilisateur (optionnel)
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

    // ✅ Login : vérifie le token Firebase, crée l’utilisateur si nécessaire et génère un JWT
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        String firebaseToken = request.get("firebaseToken");

        try {
            FirebaseToken decodedToken = FirebaseAuth.getInstance().verifyIdToken(firebaseToken);
            String uid = decodedToken.getUid();
            String email = decodedToken.getEmail();

            // Vérifier si l’utilisateur existe déjà en base
            Optional<User> existingUser = authService.getByFirebaseUid(uid);

            if (existingUser.isEmpty()) {
                // Créer automatiquement l’utilisateur
                User newUser = new User();
                newUser.setFirebaseUid(uid);
                newUser.setEmail(email);
                authService.register(newUser);
            }

            // Générer un JWT basé sur l’UID Firebase
            String jwt = jwtUtil.generateToken(uid);

            return ResponseEntity.ok(Map.of("jwt", jwt));
        } catch (FirebaseAuthException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Firebase token");
        }
    }
}
