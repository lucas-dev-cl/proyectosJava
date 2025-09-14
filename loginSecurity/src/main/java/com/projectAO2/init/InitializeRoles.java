package com.projectAO2.init;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import com.projectAO2.Model.ERole;
import com.projectAO2.Model.RoleEntity;
import com.projectAO2.Repository.RoleRepository;

@Service
public class InitializeRoles implements CommandLineRunner{

	@Autowired
	private RoleRepository roleRepository;
	
	@Override
	public void run(String... args) throws Exception {
		List<ERole> roles = Arrays.asList(ERole.values());
		roles.stream().forEach(role -> 
	    	roleRepository.findByErole(role).orElseGet(() -> {
		    	System.out.println("Guardando rol: " + role);
		        return roleRepository.save(new RoleEntity(role));
		    }) 
		); 
	}

}
