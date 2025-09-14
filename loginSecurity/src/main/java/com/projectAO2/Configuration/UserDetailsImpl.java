package com.projectAO2.Configuration;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.projectAO2.Model.UserEntity;

public class UserDetailsImpl implements UserDetails{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String name; 
	private String password; 
	private Collection<? extends GrantedAuthority> authorities;
	
	public UserDetailsImpl(String name, String password, Collection<? extends GrantedAuthority> authorities) {
		this.name = name; 
		this.password = password; 
		this.authorities = authorities;
	}
	
	public static UserDetailsImpl build(UserEntity userEntity) {
		Set<GrantedAuthority> authorities = userEntity.getRoles().stream()
				.map(r -> new SimpleGrantedAuthority(r.getErole().name()))
				.collect(Collectors.toSet());
		
		return new UserDetailsImpl(userEntity.getName(), userEntity.getPassword(), authorities);
	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return authorities;
	}

	@Override
	public String getPassword() {
		return password;
	}

	@Override
	public String getUsername() {
		return name;
	}
	
	
	@Override
	public boolean isAccountNonExpired() {
	    return true;
	}

	@Override
	public boolean isAccountNonLocked() {
	    return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
	    return true;
	}

	@Override
	public boolean isEnabled() {
	    return true;
	}

}
