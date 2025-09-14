package com.projectAO2.Service;

import com.projectAO2.DTO.UserDTO;
import com.projectAO2.Model.ERole;
import com.projectAO2.Model.UserEntity;

public interface IUserService {

	public UserEntity createUser(UserDTO userDto, ERole erole);
	
	public UserEntity findById(Long id); 
	
}
