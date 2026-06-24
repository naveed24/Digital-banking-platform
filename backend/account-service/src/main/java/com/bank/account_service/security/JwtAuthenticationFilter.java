package com.bank.account_service.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	private final JwtUtil jwtUtil;
	
	
	
	public JwtAuthenticationFilter(JwtUtil jwtUtil) {
		this.jwtUtil = jwtUtil;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		System.out.println("JWT Filter Executed");
		
		String authHeader = request.getHeader("Authorization");
		
		
		System.out.println("Authorization Header =" + authHeader);
		
		if(authHeader == null || !authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}
		
		String token=authHeader.substring(7);
		
		System.out.println("Valid Token = "
		        + jwtUtil.validateToken(token));
		
		
		try {
		String email=jwtUtil.extractEmail(token);
		
		System.out.println("Email = " + email);

		System.out.println(
		        "Valid Token = "
		        + jwtUtil.validateToken(token));
		
		if(jwtUtil.validateToken(token) && SecurityContextHolder.getContext().getAuthentication()==null) {
			
			UsernamePasswordAuthenticationToken authentication= new UsernamePasswordAuthenticationToken(email, null, null);
			
			SecurityContextHolder.getContext().setAuthentication(authentication);
		}
		
		}
		catch(Exception e) {
			
		}
		
		
		filterChain.doFilter(request, response);
		
	}
	
	
 
}
