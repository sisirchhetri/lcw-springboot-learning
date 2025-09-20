package com.elearn.app.controllers;


import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elearn.app.config.security.JwtUtil;
import com.elearn.app.dtos.CustomUserDetails;
import com.elearn.app.dtos.JwtResponse;
import com.elearn.app.dtos.LoginRequest;
import com.elearn.app.dtos.UserDto;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
	
//	@Autowired
//	AuthenticationManager authenticationManager;
	
	@Autowired
	UserDetailsService userDetailsService;
	
	@Autowired
	JwtUtil jwtUtil;
	
	@Autowired
	ModelMapper modelMapper;

	@PostMapping("/login")
	public ResponseEntity<?> createToken(@RequestBody LoginRequest loginRequest){
		
//		userDetailsService.loadUserByUsername(loginRequest.getUsername());
		try {
			UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword());
			Authentication authenticatedUser = null ;// authenticationManager.authenticate(authenticationToken);
			
		} catch (AuthenticationException e) {
			throw new BadCredentialsException("Invalid username or password");
		}
		
		CustomUserDetails userDetails = (CustomUserDetails) userDetailsService.loadUserByUsername(loginRequest.getUsername());
		String token = jwtUtil.generateToken(userDetails.getUsername());
		
		 
		 
		 JwtResponse jwtBuild = JwtResponse.builder()
		 			.userDto(modelMapper.map(userDetails.getUser(), UserDto.class))
		 			.token(token)
		 			.build();
		
		
		
		return ResponseEntity.ok(jwtBuild);
	}

}
