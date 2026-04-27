package com.fiabilidev.utils;

import java.util.Date;

import javax.crypto.SecretKey;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Jwts;
import lombok.experimental.UtilityClass;

/**
 * Utility class for tokens
 */
@UtilityClass
public class TokenUtil {

    private static final SecretKey SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS512);

    private static final int ONE_DAY_IN_MILLISECONDS = 86400000;

    /**
     * Generates a JWT token using the email as principal id
     * @param userEmail the user's email
     * @return generated JWT token
     */
    public static String generateToken(String userEmail, String role) {
        return Jwts.builder()
                .setSubject(userEmail)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + ONE_DAY_IN_MILLISECONDS))
                .signWith(Keys.hmacShaKeyFor(SECRET_KEY.getEncoded()), SignatureAlgorithm.HS512)
                .compact();
    }

    /**
     * Extracts the user's email from the token
     * @param token JWT token
     * @return user's email
     */
    public static String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(Keys.hmacShaKeyFor(SECRET_KEY.getEncoded()))
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public static String extractRole(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(Keys.hmacShaKeyFor(SECRET_KEY.getEncoded()))
                .build()
                .parseClaimsJws(token)
                .getBody()
                .get("role", String.class);
    }

    /**
     * Verifies if the token is valid and return True if so, false otherwise.
     * @param token the verified token
     * @return true if the token is valid, false otherwise
     */
    public static boolean isTokenValid(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(Keys.hmacShaKeyFor(SECRET_KEY.getEncoded()))
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}
