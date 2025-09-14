package com.projectAO2.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "role")
public class RoleEntity {

	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private Long id; 
	@Enumerated(EnumType.STRING)
	private ERole erole;

	public RoleEntity() {}
	
	public RoleEntity(ERole erole) {
		this.erole = erole;
	}
	
	public Long getId() {
		return id;
	}
	
	public ERole getErole() {
		return erole;
	}
	public void setErole(ERole erole) {
		this.erole = erole;
	} 
	
	
	
	
}
