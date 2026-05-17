package com.examen.pedidos.service;

import com.examen.pedidos.dto.*;
import com.examen.pedidos.entity.Pedido;
import com.examen.pedidos.exception.PedidoNotFoundException;
import com.examen.pedidos.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

	private final PedidoRepository pedidoRepository;

	@Override
	public PedidoResponseDTO registrar(PedidoRequestDTO dto) {
		Pedido pedido = new Pedido();
		pedido.setCliente(dto.getCliente());
		pedido.setCorreoCliente(dto.getCorreoCliente());
		pedido.setProductoId(dto.getProductoId());
		pedido.setNombreProducto(dto.getNombreProducto());
		pedido.setCantidad(dto.getCantidad());
		pedido.setPrecioUnitario(dto.getPrecioUnitario());
		pedido.setTotal(dto.getPrecioUnitario().multiply(BigDecimal.valueOf(dto.getCantidad())));
		pedido.setEstado("REGISTRADO");
		pedido.setFechaPedido(LocalDateTime.now());

		Pedido guardado = pedidoRepository.save(pedido);
		return toResponseDTO(guardado);
	}

	@Override
	public List<PedidoResponseDTO> listarTodos() {
		return pedidoRepository.findAll()
				.stream()
				.map(this::toResponseDTO)
				.collect(Collectors.toList());
	}

	@Override
	public PedidoResponseDTO buscarPorId(Long id) {
		Pedido pedido = pedidoRepository.findById(id)
				.orElseThrow(() -> new PedidoNotFoundException(id));
		return toResponseDTO(pedido);
	}

	@Override
	public PedidoResponseDTO actualizarEstado(Long id, EstadoPedidoDTO dto) {
		Pedido pedido = pedidoRepository.findById(id)
				.orElseThrow(() -> new PedidoNotFoundException(id));
		pedido.setEstado(dto.getEstado());
		Pedido actualizado = pedidoRepository.save(pedido);
		return toResponseDTO(actualizado);
	}

	@Override
	public void cancelarPedido(Long id) {
		Pedido pedido = pedidoRepository.findById(id)
				.orElseThrow(() -> new PedidoNotFoundException(id));
		pedido.setEstado("CANCELADO");
		pedidoRepository.save(pedido);
	}

	private PedidoResponseDTO toResponseDTO(Pedido pedido) {
		PedidoResponseDTO dto = new PedidoResponseDTO();
		dto.setId(pedido.getId());
		dto.setCliente(pedido.getCliente());
		dto.setCorreoCliente(pedido.getCorreoCliente());
		dto.setProductoId(pedido.getProductoId());
		dto.setNombreProducto(pedido.getNombreProducto());
		dto.setCantidad(pedido.getCantidad());
		dto.setPrecioUnitario(pedido.getPrecioUnitario());
		dto.setTotal(pedido.getTotal());
		dto.setEstado(pedido.getEstado());
		dto.setFechaPedido(pedido.getFechaPedido());
		return dto;
	}

}
