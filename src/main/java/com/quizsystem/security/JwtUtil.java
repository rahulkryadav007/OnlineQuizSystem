package com.quizsystem.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

// This class handles everything related to JWT tokens
// JWT = JSON Web Token - a way to securely send information between parties
@Component
public class JwtUtil {

    // Read JWT secret from application.properties
    @Value("${app.jwt.secret}")
    private String jwtSecret;

    // Read token expiration time from application.properties
    @Value("${app.jwt.expiration}")
    private long jwtExpiration;

    // Generate a new JWT token for the given user
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        // You can add extra data (claims) to the token here if needed
        return createToken(claims, userDetails.getUsername());
    }

    // Build the actual JWT token
    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)          // Usually the user's email
                .setIssuedAt(new Date())       // When the token was created
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration)) // When it expires
                .signWith(getSigningKey(), SignatureAlgorithm.HS256) // Sign with our secret key
                .compact();
    }

    // Validate if the token belongs to the given user and is not expired
    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    // Get the email/username from the token
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // Check if the token has expired
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    // Get expiration date from token
    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    // Generic method to extract any claim from the token
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    // Parse and get all claims from the token
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // Convert the secret string into a cryptographic key
    private Key getSigningKey() {
        byte[] keyBytes = jwtSecret.getBytes();
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
