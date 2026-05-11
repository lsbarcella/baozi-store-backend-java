package com.example.backend.cliente;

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
@RequestMapping("/clientes")
public class ClienteController {

	private final ClienteService clienteService;

	public ClienteController(ClienteService clienteService) {
		this.clienteService = clienteService;
	}

	@PostMapping
	public ResponseEntity<ClienteResponse> criar(@Valid @RequestBody ClienteRequest request) {
		ClienteResponse response = clienteService.criar(request);
		return ResponseEntity.created(URI.create("/clientes/" + response.id())).body(response);
	}

	@GetMapping("/{id}")
	public ClienteResponse buscarPorId(@PathVariable Long id) {
		return clienteService.buscarPorId(id);
	}

	@GetMapping
	public List<ClienteResponse> listarTodos() {
		return clienteService.listarTodos();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagar(@PathVariable Long id) {
		clienteService.apagar(id);
		return ResponseEntity.noContent().build();
	}
}
