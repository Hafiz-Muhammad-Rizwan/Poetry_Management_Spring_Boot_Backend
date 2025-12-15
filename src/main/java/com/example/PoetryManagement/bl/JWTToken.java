package com.example.PoetryManagement.bl;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;


@Component
public class JWTToken {

	  private final String SECRET_KEY = "MySuperSecretKeyForJWTGeneration12345"; // min 32 chars
	    private final long EXPIRATION_MS = 1000 * 60 * 60; // 1 hour

	    private Key getSigningKey() {
	        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
	    }

	    // Generate JWT Token
	    public String generateToken(String username) {
	        return Jwts.builder()
	                .setSubject(username)
	                .setIssuedAt(new Date())
	                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_MS))
	                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
	                .compact();
	    }

	    // Validate JWT Token
	    public boolean validateToken(String token, String username) {
	        String tokenUsername = extractUsername(token);
	        return (tokenUsername.equals(username) && !isTokenExpired(token));
	    }

	    // Extract username from token
	    public String extractUsername(String token) {
	        return Jwts.parserBuilder()
	                .setSigningKey(getSigningKey())
	                .build()
	                .parseClaimsJws(token)
	                .getBody()
	                .getSubject();
	    }

	    // Check expiration
	    private boolean isTokenExpired(String token) {
	        Date expiration = Jwts.parserBuilder()
	                .setSigningKey(getSigningKey())
	                .build()
	                .parseClaimsJws(token)
	                .getBody()
	                .getExpiration();
	        return expiration.before(new Date());
	    }
}
