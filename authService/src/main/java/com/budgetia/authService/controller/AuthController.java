package com.budgetia.authService.controller;
import java.util.Date;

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

// @CrossOrigin(
//     origins = "*",
//     allowedHeaders = "*",
//     methods = { RequestMethod.GET, RequestMethod.POST, RequestMethod.OPTIONS }
// )


@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ Register : reçoit firebaseToken depuis Flutter
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> request) {
        String firebaseToken = request.get("firebaseToken");

        try {
            FirebaseToken decodedToken = FirebaseAuth.getInstance().verifyIdToken(firebaseToken);
            String uid = decodedToken.getUid();
            String email = decodedToken.getEmail();

            // Vérifier si l’utilisateur existe déjà
            Optional<User> existingUser = authService.getByFirebaseUid(uid);
            if (existingUser.isPresent()) {
                return ResponseEntity.status(HttpStatus.CONFLICT).body("User already exists");
            }

            // Créer un nouvel utilisateur
            User newUser = new User();
            newUser.setFirebaseUid(uid);
            newUser.setEmail(email);
            newUser.setCreatedAt(new Date());
            newUser.setRole("USER");

            authService.register(newUser);

            return ResponseEntity.ok("User registered successfully in MongoDB");
        } catch (FirebaseAuthException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Firebase token");
        }
    }

    // ✅ Login : inchangé qdim
    // @PostMapping("/login")
    // public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
    //     String firebaseToken = request.get("firebaseToken");

    //     try {
    //         FirebaseToken decodedToken = FirebaseAuth.getInstance().verifyIdToken(firebaseToken);
    //         String uid = decodedToken.getUid();
    //         String email = decodedToken.getEmail();

    //         // Vérifier si l’utilisateur existe déjà
    //         Optional<User> existingUser = authService.getByFirebaseUid(uid);
    //         if (existingUser.isEmpty()) {
    //             User newUser = new User();
    //             newUser.setFirebaseUid(uid);
    //             newUser.setEmail(email);
    //             newUser.setCreatedAt(new Date());
    //             newUser.setRole("USER");
    //             authService.register(newUser);
    //         }

    //         // Générer un JWT
    //         String jwt = jwtUtil.generateToken(uid);

    //         return ResponseEntity.ok(Map.of("jwt", jwt));
    //     } catch (FirebaseAuthException e) {
    //         return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Firebase token");
    //     }
    // }

    @PostMapping("/login")
public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
    String firebaseToken = request.get("firebaseToken");

    System.out.println("=== LOGIN CALLED ===");
    System.out.println("Firebase token received: " + (firebaseToken != null));
    if (firebaseToken != null) {
        System.out.println("Token length: " + firebaseToken.length());
    }

    try {
        FirebaseToken decodedToken =
            FirebaseAuth.getInstance().verifyIdToken(firebaseToken);

        System.out.println("Firebase UID: " + decodedToken.getUid());
        System.out.println("Firebase EMAIL: " + decodedToken.getEmail());

        String uid = decodedToken.getUid();

        String jwt = jwtUtil.generateToken(uid);
        return ResponseEntity.ok(Map.of("jwt", jwt));

    } catch (FirebaseAuthException e) {
        System.out.println("🔥 FIREBASE AUTH ERROR 🔥");
        System.out.println("Error code: " + e.getErrorCode());
        System.out.println("Message: " + e.getMessage());
        e.printStackTrace();

        return ResponseEntity
            .status(HttpStatus.UNAUTHORIZED)
            .body(e.getErrorCode());
    }
}

}
