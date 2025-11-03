package com.amazonia.servicios;

import com.amazonia.entidades.*;

public interface AnonimoService {
	Iterable<Producto> listarProductos();

	Iterable<Producto> listadoProductos(Long idCategoria);

	Iterable<Categoria> listarCategorias();

	Producto detalleProducto(Long idProducto);

}
