package com.examen.pedidos.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoRequestDTO {

	@NotBlank(message = "El nombre del cliente es obligatorio")
	private String cliente;

	@NotBlank
	@Email(message = "El correo debe tener formato válido")
	private String correoCliente;

	@NotNull(message = "El ID del producto es obligatorio")
	private Long productoId;

	@NotBlank(message = "El nombre del producto es obligatorio")
	private String nombreProducto;

	@NotNull
	@Positive(message = "La cantidad debe ser mayor a cero")
	private Integer cantidad;

	@NotNull
	@Positive(message = "El precio unitario debe ser mayor a cero")
	private BigDecimal precioUnitario;

}
