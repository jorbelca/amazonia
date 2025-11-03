package com.amazonia.servicios;

import java.util.Optional;

import com.amazonia.entidades.*;

public interface AdministradorService extends AnonimoService {
	Producto crearProducto(Producto producto);

	Categoria crearCategoria(Categoria categoria);

	Producto actualizarProducto(Producto producto);

	void eliminarProducto(Long idProducto);

	Iterable<Usuario> listarUsuarios();

	Optional<Producto> obtenerProductoPorId(Long id);

}
