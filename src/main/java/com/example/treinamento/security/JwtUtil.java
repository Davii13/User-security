package com.example.treinamento.security;
import java.security.Key;
import java.util.*;
import io.jsonwebtoken.JwtException;

import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
public class JwtUtil {
    //faz a criptgrafia.
    private static final Key key=Keys.secretKeyFor(SignatureAlgorithm.HS256);

  //token()
    private static long EXPIRATION_TIME= 86400000;

    public static String generateToken(String username){
        return Jwts.builder()
        .setSubject(username)
        .setExpiration(new Date(System.currentTimeMillis()+ EXPIRATION_TIME))
        .signWith(key,SignatureAlgorithm.HS256)
        .compact();
    }

    public static String extractUsername(String token){
        return Jwts.parserBuilder().setSigningKey(key).build()
        .parseClaimsJws(token).getBody().getSubject();
    }


    public static boolean validateToken(String token){
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }
}
