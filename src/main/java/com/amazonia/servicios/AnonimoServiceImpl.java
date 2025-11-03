package com.amazonia.servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.amazonia.entidades.*;
import com.amazonia.repositorios.*;

@Primary
@Service
public class AnonimoServiceImpl implements AnonimoService {

	@Autowired
	protected ProductoRepository productoRepository;
	@Autowired
	protected CategoriaRepository categoriaRepository;

	@Override
	public Iterable<Producto> listarProductos() {
		return productoRepository.findAll();
	}

	@Override
	public Iterable<Producto> listadoProductos(Long idCategoria) {
		if (idCategoria == null) {
			return listarProductos();
		}
		return productoRepository.findByCategoriaId(idCategoria);
	}

	@Override
	public Iterable<Categoria> listarCategorias() {
		return categoriaRepository.findAll();
	}

	@Override
	public Producto detalleProducto(Long idProducto) {
		return productoRepository.findById(idProducto).orElse(null);
	}

}
