package com.projectAO2.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.projectAO2.Model.ERole;
import com.projectAO2.Model.RoleEntity;

@Repository
public interface RoleRepository extends JpaRepository<RoleEntity, Long>{

	public Optional<RoleEntity> findByErole(ERole erole);
	
}
