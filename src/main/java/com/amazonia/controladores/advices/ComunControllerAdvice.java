package com.amazonia.controladores.advices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.amazonia.servicios.AnonimoService;
import com.amazonia.sesion.Carrito;

@ControllerAdvice
public class ComunControllerAdvice {
	@Autowired
	private Carrito carrito;
	@Autowired
	private AnonimoService anonimoService;

	@ModelAttribute
	private void categorias(Model modelo) {
		modelo.addAttribute("categorias", anonimoService.listarCategorias());
		modelo.addAttribute("carrito", carrito);
	}
}
