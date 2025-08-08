package com.BankEMI.Security;

import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component

public class JWTUtil {
	
	
	private final String jwtSecret = "secretkey";
	private final long jwtExpirationTime = 86400000;
	
	public String generationToken(String userName) {
		
		return  Jwts.builder()
				.setSubject(userName)
				.setIssuedAt(new Date())
				.setExpiration(new Date(new Date()
				.getTime()+jwtExpirationTime))
				.signWith(SignatureAlgorithm.HS512,jwtSecret)
				.compact();
	}
	
	public String extractUserName(String token) {
		return Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token).getBody().getSubject();
	}
	
	public boolean validToken(String token) {
		
		try {
			Jwts.parser().setSigningKey(jwtSecret).parsePlaintextJws(token);
			return true;
			
			
		} catch (Exception e) {
			return false;
		}
	}

}
