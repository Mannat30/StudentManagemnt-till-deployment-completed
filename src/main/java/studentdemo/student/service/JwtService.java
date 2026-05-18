package studentdemo.student.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Service
public class JwtService {

    private final String SECRET =
            "mysecretkeymysecretkeymysecretkey123456";

    private Key getKey(){

        return Keys.hmacShaKeyFor(
                SECRET.getBytes(
                        StandardCharsets.UTF_8
                )
        );
    }

    public String generateToken(
            String username){

        return Jwts.builder()

                .setSubject(username)

                .setIssuedAt(
                        new Date()
                )

                .setExpiration(
                        new Date(
                                System.currentTimeMillis()
                                        +1000*60*60
                        )
                )

                .signWith(
                        getKey()
                )

                .compact();
    }

    public String extractUsername(
            String token){

        Claims claims =

                Jwts.parserBuilder()

                        .setSigningKey(
                                getKey()
                        )

                        .build()

                        .parseClaimsJws(
                                token
                        )

                        .getBody();

        return claims.getSubject();
    }

    public boolean validateToken(
            String token,
            UserDetails user){

        String username =
                extractUsername(token);

        return username.equals(
                user.getUsername()
        );
    }
}