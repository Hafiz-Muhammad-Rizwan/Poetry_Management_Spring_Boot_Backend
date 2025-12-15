package com.example.PoetryManagement.bl;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JWTToken jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        String authHeader = request.getHeader("Authorization");
        
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7).trim();
            
            try {
                String username = jwtUtil.extractUsername(token);
                
                if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    if (jwtUtil.validateToken(token, username)) {
                        UsernamePasswordAuthenticationToken authToken = 
                            new UsernamePasswordAuthenticationToken(username, null, null);
                        SecurityContextHolder.getContext().setAuthentication(authToken);
                        System.out.println("JWT authentication successful for user: " + username);
                    } else {
                        System.err.println("JWT token validation failed for user: " + username);
                    }
                } else if (username == null) {
                    System.err.println("JWT token username extraction failed - token may be malformed");
                }
            } catch (io.jsonwebtoken.ExpiredJwtException e) {
                System.err.println("JWT token expired: " + e.getMessage());
            } catch (io.jsonwebtoken.MalformedJwtException e) {
                System.err.println("JWT token malformed: " + e.getMessage());
            } catch (io.jsonwebtoken.SignatureException e) {
                System.err.println("JWT signature verification failed: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("JWT validation error: " + e.getClass().getName() + " - " + e.getMessage());
            }
        }
        
        filterChain.doFilter(request, response);
    }
}
