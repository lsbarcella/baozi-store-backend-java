package com.example.backend.pedido;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

	private final PedidoService pedidoService;

	public PedidoController(PedidoService pedidoService) {
		this.pedidoService = pedidoService;
	}

	@PostMapping
	public ResponseEntity<PedidoResponse> criar(@Valid @RequestBody PedidoRequest request) {
		PedidoResponse response = pedidoService.criar(request);
		return ResponseEntity.created(URI.create("/pedidos/" + response.id())).body(response);
	}

	@GetMapping("/{id}")
	public PedidoResponse buscarPorId(@PathVariable Long id) {
		return pedidoService.buscarPorId(id);
	}

	@GetMapping
	public List<PedidoResponse> listarTodos() {
		return pedidoService.listarTodos();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagar(@PathVariable Long id) {
		pedidoService.apagar(id);
		return ResponseEntity.noContent().build();
	}
}
