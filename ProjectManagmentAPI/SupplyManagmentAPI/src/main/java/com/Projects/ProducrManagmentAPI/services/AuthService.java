package com.Projects.ProducrManagmentAPI.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
import java.util.HashMap;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.Projects.ProducrManagmentAPI.models.User;
import com.Projects.ProducrManagmentAPI.reposetory.UserRepo;

@Service 
public class AuthService {
    
    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    private UserRepo userRepo;

    public AuthService(UserRepo userRepo)
    {
        this.userRepo = userRepo;
    }

    private SecretKey getSigningKey()
    {
    byte[] keyBytes = Decoders.BASE64.decode(secret);
    return Keys.hmacShaKeyFor(keyBytes);
    }

    public String createUserToken(User user)
    {   
        HashMap<String, Object> claims = new HashMap<>();
        claims.put("email", user.getEmail());
        claims.put("role", user.getRole());
        return Jwts.builder()
            .subject(user.getUsername())
            .claims(claims)
            .issuedAt(new Date())
            .expiration(new Date(
                System.currentTimeMillis() + expiration
            ))
            .signWith(getSigningKey(), Jwts.SIG.HS256)
            .compact();
    }

    public Claims exractClaims(String token)
    {
        return Jwts
            .parser()
            .verifyWith(getSigningKey())
            .build()
            .parseSignedClaims(token)
            .getPayload();
    }

    public boolean isTokenValid(String token)
    {
        if (token == null || token.isBlank()) return false;

        try {
            exractClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    public User getUserFromToken(String token)
    {
        Claims claims = exractClaims(token);
        try
        {
            String email = claims.get("email", String.class);
            User user = userRepo.getUser(email);
            return user;
        }
        catch(Exception e)
        {
            return new User();
        }
    }
}
