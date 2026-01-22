package com.budgetia.authService.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // ✅ Utiliser une clé sécurisée (minimum 256 bits pour HS256)
    private final Key SECRET_KEY = Keys.hmacShaKeyFor("budgetiaSecretKeybudgetiaSecretKeybudgetiaSecretKey".getBytes());

    public String generateToken(String uid) {
        return Jwts.builder()
                .setSubject(uid)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // expire après 1h
                .signWith(SECRET_KEY, SignatureAlgorithm.HS256) // ✅ nouvelle syntaxe
                .compact();
    }

    public String validateToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}
