package com.examen.pedidos.exception;

public class PedidoNotFoundException extends RuntimeException {

	private final Long id;

	public PedidoNotFoundException(Long id) {
		super("No existe un pedido con el ID " + id);
		this.id = id;
	}

	public Long getId() {
		return id;
	}

}
