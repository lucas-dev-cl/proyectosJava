package com.projectAO2.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public class LoginRequest {

	@NotBlank(message = "Ingrese el nombre de usuario.")
	private String name; 
	@NotEmpty(message = "Ingrese la contraseña.")
	private String password; 
	
	public LoginRequest() {}

	public LoginRequest(String name, String password) {
		super();
		this.name = name;
		this.password = password;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	
}
