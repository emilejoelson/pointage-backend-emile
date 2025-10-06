package jway.service.pointage.features.authentication.services.implementation;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jway.service.pointage.features.authentication.entities.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    @Value("${security.jwt.secret-key}")
    private String secretKey;

    @Value("${security.jwt.expiration-time}")
    private long expirationDuration;

    /**
     * Generates a JWT token for the specified user and societe.
     */
    public String generateToken(User user, Long societeId) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("societeId", societeId);
        claims.put("email", user.getEmail());

        return Jwts.builder()
                .claims(claims)
                .subject(user.getEmail())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expirationDuration))
                .signWith(getKey(), Jwts.SIG.HS256)
                .compact();
    }

    /**
     * Extracts username (email) from JWT token.
     */
    public String getUserNameFromToken(String token) {
        return extractAllClaims(token).getSubject();
    }

    /**
     * Extracts Societe ID from JWT token.
     */
    public Long getSocieteIdFromToken(String token) {
        return extractAllClaims(token).get("societeId", Long.class);
    }

    /**
     * Validates token expiration and signature.
     */
    public boolean isTokenValid(String token) {
        try {
            Claims claims = extractAllClaims(token);
            Date expirationDate = claims.getExpiration();
            return expirationDate != null && expirationDate.after(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Extracts token expiration date.
     */
    public Date getExpirationDateFromToken(String token) {
        return extractAllClaims(token).getExpiration();
    }

    /**
     * Parses and validates all claims from the token.
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    /**
     * Returns the SecretKey for signing and verifying tokens.
     */
    private SecretKey getKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
