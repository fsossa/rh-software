package com.rhsoftware.backend.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class JwtService {
  private final SecretKey key;
  private final long expirationMs;
  public JwtService(@Value("${app.jwt.secret}") String secret,@Value("${app.jwt.expiration-ms}") long expirationMs){
    this.key=Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    this.expirationMs=expirationMs;
  }
  public String generateToken(UserDetails userDetails){
    Date now=new Date(); Date exp=new Date(now.getTime()+expirationMs);
    return Jwts.builder().subject(userDetails.getUsername()).issuedAt(now).expiration(exp).signWith(key).compact();
  }
  public String extractUsername(String token){ return extractClaims(token).getSubject(); }
  public boolean isTokenValid(String token,UserDetails userDetails){
    return extractUsername(token).equals(userDetails.getUsername()) && !extractClaims(token).getExpiration().before(new Date());
  }
  private Claims extractClaims(String token){
    return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
  }
}