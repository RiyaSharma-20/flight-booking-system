package com.example.flight_booking_system.security;
 
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
 
import javax.crypto.SecretKey;
 
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
 
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
 
@Component
public class JwtUtil {
 
    @Value("${jwt.secret}")
    private String jwtSecret;
 
    @Value("${jwt.expiration}")
    private long jwtExpiration;
 
    /**
     * Generate Secret Key
     */
    private SecretKey getSigningKey() {
 
        return Keys.hmacShaKeyFor(
                jwtSecret.getBytes(StandardCharsets.UTF_8));
 
    }
 
    /**
     * Generate JWT Token
     */
    public String generateToken(String email) {
 
        Date now = new Date();
 
        Date expiryDate =
                new Date(now.getTime() + jwtExpiration);
 
        return Jwts.builder()
 
                .subject(email)
 
                .issuedAt(now)
 
                .expiration(expiryDate)
 
                .signWith(getSigningKey())
 
                .compact();
 
    }
 
    /**
     * Extract Email
     */
    public String extractEmail(String token) {
 
        return extractClaims(token).getSubject();
 
    }
 
    /**
     * Extract Expiration Date
     */
    public Date extractExpiration(String token) {
 
        return extractClaims(token).getExpiration();
 
    }
 
    /**
     * Check Expiration
     */
    public boolean isTokenExpired(String token) {
 
        return extractExpiration(token).before(new Date());
 
    }
 
    /**
     * Validate Token
     */
    public boolean validateToken(String token,
                                 String email) {
 
        String extractedEmail =
                extractEmail(token);
 
        return extractedEmail.equals(email)
                && !isTokenExpired(token);
 
    }
 
    /**
     * Extract Claims
     */
    private Claims extractClaims(String token) {
 
        return Jwts.parser()
 
                .verifyWith(getSigningKey())
 
                .build()
 
                .parseSignedClaims(token)
 
                .getPayload();
 
    }
 
}
 