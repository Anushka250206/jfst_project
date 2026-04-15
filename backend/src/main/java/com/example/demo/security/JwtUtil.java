
package com.example.demo.security;
import io.jsonwebtoken.*;
import java.util.Date;

public class JwtUtil {
 private String SECRET="secretkey";

 public String generateToken(String email){
  return Jwts.builder().setSubject(email)
  .setIssuedAt(new Date())
  .setExpiration(new Date(System.currentTimeMillis()+3600000))
  .signWith(SignatureAlgorithm.HS256,SECRET).compact();
 }
}
