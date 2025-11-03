package com.amazonia.repositorios;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.amazonia.entidades.Usuario;

@RepositoryRestResource(path = "usuarios", collectionResourceRel = "users")
public interface UsuarioRepository extends CrudRepository<Usuario, Long> {
	Optional<Usuario> findByEmail(String email);
}
