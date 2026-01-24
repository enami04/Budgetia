package com.transactionservice.config;

import java.io.IOException;
import java.util.Collections;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(JwtFilter.class);

    private final JwtUtil jwtUtil;

    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        log.info("➡️ Requête entrante : {} {}", request.getMethod(), request.getRequestURI());

        String header = request.getHeader("Authorization");
        log.info("📩 Authorization header = {}", header);

        if (header == null || !header.startsWith("Bearer ")) {
            log.warn("⚠️ Pas de header Authorization ou mauvais format");
            filterChain.doFilter(request, response);
            return;
        }

        try {
            String token = header.substring(7);
            log.debug("🔐 Token extrait = {}", token);

            String userId = jwtUtil.validateAndExtractUserId(token);

            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(
                            userId,
                            null,
                            Collections.emptyList()
                    );

            SecurityContextHolder.getContext().setAuthentication(authentication);
            log.info("✅ Authentification OK pour userId={}", userId);

        } catch (Exception e) {
            log.error("❌ ERREUR JWT : {}", e.getMessage(), e);
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        filterChain.doFilter(request, response);
    }
}









// package com.transactionservice.config;

// import java.io.IOException;
// import java.util.Collections;

// import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
// import org.springframework.security.core.context.SecurityContextHolder;
// import org.springframework.stereotype.Component;
// import org.springframework.web.filter.OncePerRequestFilter;

// import jakarta.servlet.FilterChain;
// import jakarta.servlet.ServletException;
// import jakarta.servlet.http.HttpServletRequest;
// import jakarta.servlet.http.HttpServletResponse;

// @Component
// public class JwtFilter extends OncePerRequestFilter {

//     private final JwtUtil jwtUtil;

//     public JwtFilter(JwtUtil jwtUtil) {
//         this.jwtUtil = jwtUtil;
//     }

//     @Override
//     protected void doFilterInternal(
//             HttpServletRequest request,
//             HttpServletResponse response,
//             FilterChain filterChain
//     ) throws ServletException, IOException {

//         String header = request.getHeader("Authorization");

//         if (header == null || !header.startsWith("Bearer ")) {
//             filterChain.doFilter(request, response);
//             return;
//         }

//         try {
//             String token = header.substring(7);
//             String userId = jwtUtil.validateAndExtractUserId(token);

//             UsernamePasswordAuthenticationToken authentication =
//                     new UsernamePasswordAuthenticationToken(
//                             userId,
//                             null,
//                             Collections.emptyList()
//                     );

//             SecurityContextHolder.getContext().setAuthentication(authentication);

//         } catch (Exception e) {
//             response.setStatus(HttpServletResponse.SC_FORBIDDEN);
//             return;
//         }

//         filterChain.doFilter(request, response);
//     }
// }

