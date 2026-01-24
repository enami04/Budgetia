package com.transactionservice.config;

import java.nio.charset.StandardCharsets;
import java.security.Key;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private static final Logger log = LoggerFactory.getLogger(JwtUtil.class);

    private final Key key;

    public JwtUtil(@Value("${jwt.secret}") String secret) {

        log.info("🔑 Initialisation JwtUtil");
        log.info("🔑 Longueur de la clé JWT = {}", secret.length());

        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String validateAndExtractUserId(String token) {

        log.info("🧪 Validation du token JWT");
        log.debug("🧪 Token reçu = {}", token);

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();

        log.info("✅ JWT valide");
        log.info("👤 Subject (userId) = {}", claims.getSubject());
        log.info("⏰ Expiration = {}", claims.getExpiration());

        return claims.getSubject();
    }
}









// package com.transactionservice.config;

// import java.nio.charset.StandardCharsets;
// import java.security.Key;

// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.stereotype.Component;

// import io.jsonwebtoken.Claims;
// import io.jsonwebtoken.Jwts;
// import io.jsonwebtoken.security.Keys;

// @Component
// public class JwtUtil {

//     private final Key key;

//     public JwtUtil(@Value("${jwt.secret}") String secret) {
//         this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
//     }

//     public String validateAndExtractUserId(String token) {

//         Claims claims = Jwts.parserBuilder()
//                 .setSigningKey(key)
//                 .build()
//                 .parseClaimsJws(token)
//                 .getBody();

//         return claims.getSubject(); // userId
//     }
// }
