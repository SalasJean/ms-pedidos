package com.examen.pedidos.exception;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {

	private String mensaje;
	private String detalle;
	private LocalDateTime fecha;

}
