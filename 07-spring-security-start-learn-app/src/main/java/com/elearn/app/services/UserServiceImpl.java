package com.elearn.app.services;

import java.util.Date;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.elearn.app.config.AppConstants;
import com.elearn.app.dtos.UserDto;
import com.elearn.app.entities.Role;
import com.elearn.app.entities.User;
import com.elearn.app.exceptions.ResourceNotFoundException;
import com.elearn.app.repositories.RoleRepo;
import com.elearn.app.repositories.UserRepo;
@Service
public class UserServiceImpl implements UserService {
	
	private UserDto userDto;
	private UserRepo userRepo;
	private ModelMapper modelMapper;
	private RoleRepo roleRepo;
	private PasswordEncoder passwordEncoder;
	
	
	public UserServiceImpl(UserRepo userRepo, ModelMapper modelMapper, RoleRepo roleRepo, PasswordEncoder passwordEncoder) {
		this.userRepo = userRepo;
		this.modelMapper = modelMapper;
		this.roleRepo = roleRepo;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public UserDto create(UserDto userDto) {
		
		User user = modelMapper.map(userDto, User.class);
		user.setUserId(UUID.randomUUID().toString().substring(0,5));
		user.setEmailVerified(false);
		user.setSmsVerified(false);
		user.setCreatedAt(new Date());
		user.setProfilePath(AppConstants.PROFILE_PIC_PATH);
		user.setPassword(this.passwordEncoder.encode(userDto.getPassword()));
		
		
		Role role = roleRepo.findByRoleName(AppConstants.ROLE_GUEST)
				.orElseThrow( ()-> new ResourceNotFoundException("ROLE Not Found"));
		//user.assignRole(role1);
		
		user.assignRole(role);
		
		User savedUser = userRepo.save(user);
		
		return modelMapper.map(savedUser, UserDto.class);
	}
	
	@Override
	public UserDto getUserById(String id) {
		
		User user = userRepo.findById(id).orElseThrow( ()-> new ResourceNotFoundException("User Not Found"));
		return modelMapper.map(user, UserDto.class);
	}
	

}
