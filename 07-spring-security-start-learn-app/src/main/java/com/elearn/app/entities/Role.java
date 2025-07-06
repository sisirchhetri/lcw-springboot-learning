package com.elearn.app.entities;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name ="roles")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor 
public class Role {
	
	@Id
	//@GeneratedValue(strategy =GenerationType.IDENTITY )
	private Integer id;
	
	private String roleName;
	
	@ManyToMany
	@JoinTable(name = "roles_user")  
	private Set<User> users = new HashSet<>();
}
