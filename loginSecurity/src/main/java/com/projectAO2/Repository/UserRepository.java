package com.projectAO2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.projectAO2.Model.UserEntity;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long>{

	public UserEntity findByName(String name);
	
	public boolean existsByEmail(String email);
	
	public boolean existsByName(String name);
	
}
