package com.project_sunshine.ai_assistant_marketplace.security.jwt;

import com.project_sunshine.ai_assistant_marketplace.exception.JwtAuthenticationException;
import io.jsonwebtoken.*;

import org.springframework.stereotype.Component;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Date;

@Component
public class JwtUtil {
    private final KeyPair keyPair;
    private final long jwtExpiration = 86400000;

    public JwtUtil(KeyPair keyPair) {
        this.keyPair = keyPair;
    }

    public String generateToken(String username) {
        PrivateKey privateKey=keyPair.getPrivate();

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(privateKey,SignatureAlgorithm.RS256)
                .compact();
    }


    public String getUsernameFromToken(String token) {
        try {
            PublicKey publicKey = keyPair.getPublic();  // Get public key for verification

            return Jwts.parserBuilder()                 // Start parsing JWT
                    .setSigningKey(publicKey)           // Use public key to verify signature
                    .build()                            // Build the parser
                    .parseClaimsJws(token)              // Parse and verify token
                    .getBody()                          // Get claims body
                    .getSubject();                      // Extract username from subject
        } catch (ExpiredJwtException e) {
            throw new JwtAuthenticationException("JWT token has expired");
        } catch (UnsupportedJwtException e) {
            throw new JwtAuthenticationException("JWT token is unsupported");
        } catch (MalformedJwtException e) {
            throw new JwtAuthenticationException("JWT token is malformed");
        } catch (SecurityException e) {
            throw new JwtAuthenticationException("JWT signature verification failed");
        } catch (IllegalArgumentException e) {
            throw new JwtAuthenticationException("JWT token is null or empty");
        }
    }



    public void validateToken(String token) {
        try {
            PublicKey publicKey = keyPair.getPublic();

            Jwts.parserBuilder()
                    .setSigningKey(publicKey)
                    .build()
                    .parseClaimsJws(token);  // Will throw exception if invalid
        } catch (ExpiredJwtException e) {
            throw new JwtAuthenticationException("JWT token has expired");
        } catch (UnsupportedJwtException e) {
            throw new JwtAuthenticationException("JWT token is unsupported");
        } catch (MalformedJwtException e) {
            throw new JwtAuthenticationException("JWT token is malformed");
        } catch (SecurityException e) {
            throw new JwtAuthenticationException("JWT signature verification failed");
        } catch (IllegalArgumentException e) {
            throw new JwtAuthenticationException("JWT token is null or empty");
        }
    }

}
