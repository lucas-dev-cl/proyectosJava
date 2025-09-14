package com.projectAO2.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projectAO2.DTO.LoginRequest;
import com.projectAO2.DTO.UserDTO;
import com.projectAO2.Model.ERole;
import com.projectAO2.Model.UserEntity;
import com.projectAO2.Repository.UserRepository;
import com.projectAO2.Service.IUserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/ssp1")
public class RController {

	@Autowired
	private IUserService userService; 
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private UserRepository userRepository;
	
	
	@PostMapping("/registerUser")
	public ResponseEntity<?> createUserForm(@Validated @RequestBody UserDTO userDto) {
		Map<String, String> existErrors = new HashMap<String, String>();

	    if(userRepository.existsByEmail(userDto.getEmail())) {
	        existErrors.put("email", "El email ya existe");
	    }

	    if(userRepository.existsByName(userDto.getName())) {
	    	existErrors.put("name", "El usuario ya existe");
	    }

	    if (!existErrors.isEmpty()) {
	        // Retornamos todos los errores juntos
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                             .body(Map.of("existErrors", existErrors));
	    }
		
		try {			
			UserEntity user = userService.createUser(userDto, ERole.ROLE_USER);
			return ResponseEntity.ok(Map.of(
					"message", "Usuario registrado",
					"body", user));
		}
		catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	
	@PostMapping("/loginUser")
	public ResponseEntity<?> loginUserForm(@Validated @RequestBody LoginRequest loginRequest, HttpServletRequest request) {
		try {			
			UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(loginRequest.getName(), loginRequest.getPassword());
			Authentication auth = authenticationManager.authenticate(token);
			SecurityContextHolder.getContext().setAuthentication(auth);
			
	        // Solo si mantenengo la sesión en server-side
			HttpSession session = request.getSession(true);
			session.setAttribute("SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());
			
			return ResponseEntity.ok(Map.of("message", "login exitoso.",
					"body", Map.of("name", loginRequest.getName())));
		}
		catch (BadCredentialsException e) {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	                .body(Map.of("error", "Usuario o contraseña incorrectos"));
	    }
		catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error", "Ocurrió un error interno del servidor"));
		}
	}
	
}
