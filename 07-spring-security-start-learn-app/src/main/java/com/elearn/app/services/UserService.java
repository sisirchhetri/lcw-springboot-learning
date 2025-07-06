package com.elearn.app.services;

import com.elearn.app.dtos.UserDto;

public interface UserService {

	
	UserDto create(UserDto userDto);
	public UserDto getUserById(String id) ;
}
