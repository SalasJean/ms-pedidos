package com.examen.pedidos.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadoPedidoDTO {

	@NotBlank(message = "El estado es obligatorio")
	private String estado;

}
