package com.elearn.app.entities;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {
	
	@Id
	private String userId;
	
	private String name;
	
	@Column(unique = true)//user-name for login
	private String email;
	
	private String phoneNumber;
	
	private String password;
	
	private String about;
	
	private boolean active;
	
	private boolean emailVerified;
	
	private boolean smsVerified;
	
	private Date createdAt;
	
	private String profilePath;
	
	private String recentOTP;
	
	@ManyToMany(mappedBy = "users" ,cascade = CascadeType.ALL,
			fetch = FetchType.EAGER)
	private Set<Role> roles = new HashSet<>();
	
	public void assignRole(Role role) {
		
		this.roles.add(role);
		role.getUsers().add(this);
	}
	
	public void removeRole(Role role) {
		this.roles.remove(role);
		role.getUsers().remove(this);
	}
	
	
}
