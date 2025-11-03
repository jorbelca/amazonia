package com.amazonia.sesion;

import java.math.BigDecimal;
import java.util.*;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import com.amazonia.entidades.Producto;

import lombok.Getter;

@Component
@SessionScope
public class Carrito {
	@Getter
	private Collection<Producto> productos = new ArrayList<>();

	public BigDecimal getTotal() {
		return productos.stream().map(p -> p.getPrecio()).reduce((total, precio) -> precio.add(total))
				.orElse(BigDecimal.ZERO);
	}

	public void agregarProducto(Producto producto) {
		productos.add(producto);
	}
}
