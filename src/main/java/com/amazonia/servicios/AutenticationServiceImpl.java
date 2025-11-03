package com.amazonia.servicios;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.amazonia.config.UsuarioSecurity;
import com.amazonia.entidades.Usuario;
import com.amazonia.repositorios.UsuarioRepository;

@Service
public class AutenticationServiceImpl implements UserDetailsService {

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<Usuario> oUsuario = usuarioRepository.findByEmail(username);

		if (oUsuario.isEmpty()) {
			throw new UsernameNotFoundException("Usuario no encontrado");
		}

		Usuario usuario = oUsuario.get();
		UsuarioSecurity usuarioSecurity = new UsuarioSecurity();

		BeanUtils.copyProperties(usuario, usuarioSecurity);

		return usuarioSecurity;

	}

}
