package com.example.cardservice.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import org.springframework.stereotype.Component;

import java.security.Key;

@Component
public class JwtUtil {

    /* MUST BE SAME AS OTHER SERVICES */

    private final String SECRET =
            "my-secret-key-my-secret-key-my-secret-key";

    private final Key key =
            Keys.hmacShaKeyFor(
                    SECRET.getBytes()
            );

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