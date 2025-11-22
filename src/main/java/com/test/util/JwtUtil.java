package com.test.util;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil 
{
	public static final String SECRET = "12345678901234567890123456789012";
    SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());
	
	public String generateToken (String userName)
	{
		return Jwts.builder()
				.setSubject(userName)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()+3600000))
				.signWith(key,SignatureAlgorithm.HS256)
				.compact();
	}
	public String extractUsername(String token)
	{
		return Jwts.parserBuilder()
				.setSigningKey(key)
				.build()
				.parseClaimsJws(token)
				.getBody()
				.getSubject();
	}
	public boolean isValid (String token)
	{
		try
		{
			Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
			return true;
		}
		catch(Exception e)
		{
			return false;
		}
	}
}
