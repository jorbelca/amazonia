package com.amazonia.entidades;

import java.math.BigDecimal;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "productos")
public class Producto {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Size(max = 100)
	private String nombre;

	@Column(length = 2000)
	private String descripcion;

	@Lob
	@Size(max = 10000)
	private String caracteristicas;

	@Min(0)
	@NotNull
	private BigDecimal precio;

	@NotNull
	@ManyToOne
	private Categoria categoria;

}
