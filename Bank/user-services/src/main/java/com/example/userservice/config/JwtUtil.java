package com.example.userservice.config;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private final String SECRET =
            "my-secret-key-my-secret-key-my-secret-key";

    private final Key key =
            Keys.hmacShaKeyFor(SECRET.getBytes());

    /* Generate Token */

    public String generateToken(Long userId){

        return Jwts.builder()

                .setSubject(String.valueOf(userId))

                .setIssuedAt(new Date())

                .setExpiration(
                        new Date(System.currentTimeMillis()
                                + 86400000)
                )

                .signWith(key)

                .compact();

    }

    /* Validate Token */

    public boolean validateToken(String token){

        try{

            Jwts.parserBuilder()

                    .setSigningKey(key)

                    .build()

                    .parseClaimsJws(token);

            return true;

        }
        catch(Exception e){

            return false;

        }

    }

    /* Extract UserId */

    public Long extractUserId(String token){

        Claims claims =
                Jwts.parserBuilder()

                        .setSigningKey(key)

                        .build()

                        .parseClaimsJws(token)

                        .getBody();

        return Long.parseLong(
                claims.getSubject()
        );

    }

}