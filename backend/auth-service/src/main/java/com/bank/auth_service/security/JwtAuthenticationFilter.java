package com.bank.auth_service.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.bank.auth_service.entity.User;
import com.bank.auth_service.repository.UserRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	private final JwtUtil jwtUtil;
	
	private final UserRepository userRepository;
	
	public JwtAuthenticationFilter(JwtUtil jwtUtil, UserRepository userRepository ) {
		this.jwtUtil = jwtUtil;
		this.userRepository = userRepository;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String path =
		        request.getServletPath();

		if(path.equals("/api/auth/login")
		        || path.equals("/api/auth/register")) {

		    filterChain.doFilter(
		            request,
		            response);

		    return;
		}
		
		String authHeader = request.getHeader("Authorization");
		
		if(authHeader == null || !authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}
		
		String token=authHeader.substring(7);
		
		
		try {
		String email=jwtUtil.extractEmail(token);
		
		User user= userRepository.findByEmail(email)
				   .orElse(null);
		
		if(user !=null  && jwtUtil.validateToken(token, user.getEmail())) {
			
			
			if(SecurityContextHolder.getContext().getAuthentication()==null) {
		
			   UsernamePasswordAuthenticationToken
	              authentication =
	             new UsernamePasswordAuthenticationToken(
	                   user,
	                   null,
	                   null);
			SecurityContextHolder
	        .getContext()
	        .setAuthentication(
	                authentication);
			   }
	    	}
		}
		catch(Exception e) {
			
		}
		
		
		filterChain.doFilter(request, response);
		
	}
	
	
 
}
