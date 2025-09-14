package com.projectAO2.DTO;

import jakarta.validation.constraints.Email; 
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public class UserDTO {

	@NotBlank(message = "Debes ingresar un nombre.")
	private String name; 
	@Email
	@NotBlank(message = "Debes ingresar un email.")
	private String email; 
	@NotEmpty(message = "Debes ingresar una contraseña.")
	private String password;
	
	public UserDTO(){}
	
	public UserDTO(String name, String email, String password) {
		this.name = name; 
		this.email = email; 
		this.password = password; 
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

}
