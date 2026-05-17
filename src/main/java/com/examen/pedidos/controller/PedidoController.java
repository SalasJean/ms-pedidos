package com.examen.pedidos.controller;

import com.examen.pedidos.dto.*;
import com.examen.pedidos.service.PedidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

	private final PedidoService pedidoService;

	@PostMapping
	public ResponseEntity<PedidoResponseDTO> registrar(@Valid @RequestBody PedidoRequestDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(pedidoService.registrar(dto));
	}

	@GetMapping
	public ResponseEntity<List<PedidoResponseDTO>> listarTodos() {
		return ResponseEntity.ok(pedidoService.listarTodos());
	}

	@GetMapping("/{id}")
	public ResponseEntity<PedidoResponseDTO> buscarPorId(@PathVariable Long id) {
		return ResponseEntity.ok(pedidoService.buscarPorId(id));
	}

	@PatchMapping("/{id}/estado")
	public ResponseEntity<PedidoResponseDTO> actualizarEstado(
			@PathVariable Long id,
			@Valid @RequestBody EstadoPedidoDTO dto) {
		return ResponseEntity.ok(pedidoService.actualizarEstado(id, dto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> cancelarPedido(@PathVariable Long id) {
		pedidoService.cancelarPedido(id);
		return ResponseEntity.noContent().build();
	}

}
