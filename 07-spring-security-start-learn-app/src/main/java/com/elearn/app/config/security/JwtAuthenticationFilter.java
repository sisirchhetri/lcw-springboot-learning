package com.elearn.app.config.security;

import java.io.IOException;

import javax.security.sasl.AuthenticationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.elearn.app.dtos.CustomUserDetails;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter{

	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private UserDetailsService userDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException  {
		
		//Authorization : Bearer 123123123
		String authorizationHeader = request.getHeader("Authorization");
		System.out.println("Authorization Header : "+authorizationHeader);
		
		String path = request.getServletPath();
		if(path.equals("/api/v1/auth/login")) {
			System.out.println("JwtAuthentication :: Create JWT :: /auth/login ");
			filterChain.doFilter(request, response);
			return;
		}
		
		if(authorizationHeader != null && authorizationHeader.startsWith("Bearer")) {
			String token = authorizationHeader.substring(7);
			
			String username = jwtUtil.extractUsername(token);
			
			try{
				//validate
				CustomUserDetails customUserDetails = (CustomUserDetails) userDetailsService.loadUserByUsername(username);
				
				if(jwtUtil.validateToken(token, customUserDetails.getUsername())) {
					
					//set authentication to security
					UsernamePasswordAuthenticationToken userNamePwdAuthToken = 
							new UsernamePasswordAuthenticationToken(customUserDetails, null, customUserDetails.getAuthorities());
					
					userNamePwdAuthToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
					SecurityContextHolder.getContext().setAuthentication(userNamePwdAuthToken);;
				}
				
			}catch ( UsernameNotFoundException e) {
				throw new BadCredentialsException("Invalid User Details");
			}
			
		}else {
			//throw new AuthenticationException("Bearer Token Not found");
		}
		
		filterChain.doFilter(request, response);
		
	}
	
	
	
}
