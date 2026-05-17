package com.examen.pedidos.service;

import com.examen.pedidos.dto.*;
import java.util.List;

public interface PedidoService {

	PedidoResponseDTO registrar(PedidoRequestDTO dto);

	List<PedidoResponseDTO> listarTodos();

	PedidoResponseDTO buscarPorId(Long id);

	PedidoResponseDTO actualizarEstado(Long id, EstadoPedidoDTO dto);

	void cancelarPedido(Long id);

}
