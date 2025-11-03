package com.amazonia.config;

import java.util.*;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.amazonia.entidades.Usuario;

public class UsuarioSecurity extends Usuario implements UserDetails {

	private static final long serialVersionUID = 1L;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return List.of(() -> "ROLE_" + getRol());
	}

	@Override
	public String getUsername() {
		return this.getEmail();
	}

}
