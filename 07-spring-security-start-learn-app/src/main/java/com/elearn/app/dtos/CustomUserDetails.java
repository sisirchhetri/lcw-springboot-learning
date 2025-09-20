package com.elearn.app.dtos;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.elearn.app.entities.Role;
import com.elearn.app.entities.User;

import lombok.Getter;

@Getter
public class CustomUserDetails implements UserDetails {

	
	private User user;
	
	

	public CustomUserDetails(User user) {
		this.user = user;
	}

	//role and authorization
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		//Create and return user roles/authority
		
		//GrantedAuthority
		//Set<GrantedAuthority> authorities = new HashSet<>();
		Set<Role> roles = user.getRoles();
		
		Set<SimpleGrantedAuthority> roleAuthority = roles.stream()
		     .map(role -> new SimpleGrantedAuthority(role.getRoleName()))
			 .collect(Collectors.toSet());
		
		return roleAuthority;
	}

	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return user.getPassword();
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return user.getEmail();
	}


}
