package com.projectAO2.Service;

import java.util.HashSet; 
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.projectAO2.DTO.UserDTO;
import com.projectAO2.Model.ERole;
import com.projectAO2.Model.RoleEntity;
import com.projectAO2.Model.UserEntity;
import com.projectAO2.Repository.RoleRepository;
import com.projectAO2.Repository.UserRepository;

@Service
public class UserServiceImpl implements IUserService{

	@Autowired
	private UserRepository userRepository;
	
	@Autowired 
	private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder; 
	
	@Override
	public UserEntity createUser(UserDTO userDto, ERole erole) {
		String passwordEncode = passwordEncoder.encode(userDto.getPassword());
		UserEntity userEntity = new UserEntity(userDto.getName(), userDto.getEmail(), passwordEncode);
		
		RoleEntity roleEntity = roleRepository.findByErole(erole).orElseThrow(() -> new RuntimeException("No se ha encontrado el rol."));		
		Set<RoleEntity> roles = new HashSet<RoleEntity>();
		roles.add(roleEntity);
		userEntity.setRoles(roles);
		
		return userRepository.save(userEntity);
	}

	@Override
	public UserEntity findById(Long id) {
		return userRepository.findById(id).orElseThrow(() -> new RuntimeException("No se ha encontrado el usuario."));
	}
	
}
