package com.rukon.auth_service.services;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import static io.jsonwebtoken.Jwts.parser;

@Service
public class JwtService {
    public static final String SECRET_KEY = "mysecretkeymysecretkeymysecretkeymysecretkeymysecretkeymysecretkeymysecret";

           public String extractUsername(String token) {
            return extractClaim(token, Claims::getSubject);
           }

           public <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
            final Claims claims = extractAllClaims(token);
            return claimResolver.apply(claims);
           }

           public Date extractExpiration(String token) {
            return extractClaim(token, Claims::getExpiration);
           }

           public Boolean isTokenExpired(String token) {
            return extractExpiration(token).before(new Date());
           }

           public Boolean validateToken(String token, UserDetails userDetails) {
               final String username = extractUsername(token);

               return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
           }

    public String GenerateToken(String username){
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, username);
    }

           public String createToken(Map<String, Object> claims, String username) {
            return io.jsonwebtoken.Jwts.builder()
                    .setClaims(claims)
                    .setSubject(username)
                    .setIssuedAt(new Date(System.currentTimeMillis()))
                    .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))
                    .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                    .compact();
           }

           private Claims extractAllClaims(String token) {
            return parser()
                    .setSigningKey(SECRET_KEY)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
           }

           private Key getSignInKey() {
            byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
            return Keys.hmacShaKeyFor(keyBytes);
           }
}
