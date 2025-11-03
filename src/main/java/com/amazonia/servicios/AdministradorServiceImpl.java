package com.amazonia.servicios;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amazonia.entidades.*;
import com.amazonia.repositorios.UsuarioRepository;

@Service
public class AdministradorServiceImpl extends AnonimoServiceImpl implements AdministradorService {
	@Autowired
	private UsuarioRepository usuarioRepository;

	@Override
	public Producto crearProducto(Producto producto) {
		return productoRepository.save(producto);
	}

	@Override
	public Categoria crearCategoria(Categoria categoria) {
		return categoriaRepository.save(categoria);
	}

	@Override
	public void eliminarProducto(Long idProducto) {
		productoRepository.deleteById(idProducto);

	}

	@Override
	public Producto actualizarProducto(Producto producto) {
		return productoRepository.save(producto);
	}

	@Override
	public Iterable<Usuario> listarUsuarios() {
		return usuarioRepository.findAll();
	}

	@Override
	public Optional<Producto> obtenerProductoPorId(Long id) {
		return productoRepository.findById(id);
	}

}
