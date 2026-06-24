package com.bank.transaction_service.security;

import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	
	@Value("${jwt.secret}")
	private String secretKey;
	
	@Value("${jwt.expiration}")
	private long expiration;
	
	private Key getSigningKey() {
		return Keys.hmacShaKeyFor(secretKey.getBytes());
	}
	
	public String generateToken(String email) {
		
		
		return Jwts.builder()
				    .subject(email)
				    .issuedAt(new Date())
				    .expiration(new Date(System.currentTimeMillis()+expiration))
				    .signWith(getSigningKey())
				    .compact();
	}
	public String extractEmail(String token) {
		
		return extractAllClaims(token).getSubject();
	}
	public boolean validateToken(String token, String email) {
		
		
		try {
			String extractedEmail= extractEmail(token);
			
			return extractedEmail.equals(email) && !isTokenExpired(token);
			
		}
		catch(Exception e){
			return false;
		}
		
	}
	
	 public boolean validateToken(
	            String token) {

	        try {

	            return !isTokenExpired(token);

	        } catch(Exception e) {

	            return false;
	        }
	    }
	
	private Claims extractAllClaims(String token) {
		
		return Jwts.parser()
				.verifyWith((javax.crypto.SecretKey)getSigningKey())
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
	
	public Date extractExpiration(String token) {
		
		return extractAllClaims(token)
				.getExpiration();
	}
	
	public boolean isTokenExpired(String token) {
		return extractExpiration(token)
				.before(new Date());
	}

}
