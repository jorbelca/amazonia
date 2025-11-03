package com.amazonia.controladores;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.amazonia.entidades.Producto;
import com.amazonia.servicios.AdministradorService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("admin")
public class AdminController {
	@Autowired
	private AdministradorService administradorService;

	@GetMapping
	public String adminIndex(Model model) {
		model.addAttribute("productos", administradorService.listarProductos());
		model.addAttribute("usuarios", administradorService.listarUsuarios());
		return "admin/index";
	}

	@GetMapping("eliminar/{id}")
	public String eliminarProducto(@PathVariable Long id) {
		administradorService.eliminarProducto(id);
		return "redirect:/admin";
	}

	@GetMapping("crear")
	public String crearProductoForm(Model model) {
		model.addAttribute("producto", new Producto());

		return "admin/formulario";
	}

	@PostMapping("guardar")
	public String guardarProductoForm(Model model, @Valid Producto producto, BindingResult bindingResult) {
		if (bindingResult.hasErrors()) {

			return "admin/formulario";
		}
		if (producto.getId() != null) {
			administradorService.actualizarProducto(producto);

		} else {
			administradorService.crearProducto(producto);
		}

		return "redirect:/admin";
	}

	@GetMapping("editar/{id}")
	public String editarProductoForm(Model model, @PathVariable Long id) {
		Optional<Producto> productoOpt = Optional
				.ofNullable(administradorService.obtenerProductoPorId(id).orElse(null));
		model.addAttribute("producto", productoOpt);
		return "admin/formulario";
	}

}
