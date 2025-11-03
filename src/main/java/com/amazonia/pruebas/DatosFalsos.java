package com.amazonia.pruebas;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.amazonia.entidades.*;
import com.amazonia.repositorios.*;

@Component
public class DatosFalsos implements CommandLineRunner {

	@Autowired
	private CategoriaRepository categoriaRepository;
	@Autowired
	private ProductoRepository productoRepository;
	@Autowired
	private UsuarioRepository usuarioRepository;
	@Autowired
	private RolRepository rolRepository;

	@Override
	public void run(String... args) throws Exception {
		Categoria electronicaCategory = Categoria.builder().nombre("Electrónica")
				.descripcion("Dispositivos electrónicos y gadgets").build();
		Categoria ropaCategory = Categoria.builder().nombre("Ropa")
				.descripcion("Prendas de vestir para todas las edades").build();

		categoriaRepository.save(electronicaCategory);
		categoriaRepository.save(ropaCategory);

		productoRepository.saveAll(java.util.List.of(com.amazonia.entidades.Producto.builder().nombre("Smartphone XYZ")
				.descripcion("Un smartphone de última generación con pantalla OLED y cámara de 108MP")
				.precio(new BigDecimal(799.99)).categoria(electronicaCategory).build(),
				com.amazonia.entidades.Producto.builder().nombre("Laptop ABC")
						.descripcion("Laptop potente para trabajo y entretenimiento con 16GB RAM y SSD de 512GB")
						.precio(new BigDecimal(1199.99)).categoria(electronicaCategory).build(),
				com.amazonia.entidades.Producto.builder().nombre("Camiseta Casual")
						.descripcion("Camiseta cómoda y estilizada, perfecta para el uso diario")
						.precio(new BigDecimal(19.99)).categoria(ropaCategory).build(),
				com.amazonia.entidades.Producto.builder().nombre("Jeans Clásicos")
						.descripcion("Jeans duraderos y a la moda, disponibles en varios tamaños")
						.precio(new BigDecimal(49.99)).categoria(ropaCategory).build()));

		Rol adminRole = Rol.builder().nombre("ROLE_ADMIN").build();
		Rol userRole = Rol.builder().nombre("ROL_USER").build();

		adminRole = rolRepository.save(adminRole);
		userRole = rolRepository.save(userRole);

		Usuario adminUser = Usuario.builder().nombre("Admin User").email("test@test.com")
				.password("$2a$14$Oai3378fz/qrFO4Ui4V7kuSjEPuuHhP0CfWA5pfQ/gjWDzPWMNJOa").rol("ADMIN").build();
		usuarioRepository.save(adminUser);

		Usuario userUser = Usuario.builder().nombre("user User").email("test@user.com")
				.password("$2a$14$Oai3378fz/qrFO4Ui4V7kuSjEPuuHhP0CfWA5pfQ/gjWDzPWMNJOa").rol("USER").build();
		usuarioRepository.save(userUser);
	}

}
