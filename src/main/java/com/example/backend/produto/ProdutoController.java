package com.example.backend.produto;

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
@RequestMapping("/produtos")
public class ProdutoController {

	private final ProdutoService produtoService;

	public ProdutoController(ProdutoService produtoService) {
		this.produtoService = produtoService;
	}

	@PostMapping
	public ResponseEntity<ProdutoResponse> criar(@Valid @RequestBody ProdutoRequest request) {
		ProdutoResponse response = produtoService.criar(request);
		return ResponseEntity.created(URI.create("/produtos/" + response.id())).body(response);
	}

	@GetMapping("/{id}")
	public ProdutoResponse buscarPorId(@PathVariable Long id) {
		return produtoService.buscarPorId(id);
	}

	@GetMapping
	public List<ProdutoResponse> listarTodos() {
		return produtoService.listarTodos();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagar(@PathVariable Long id) {
		produtoService.apagar(id);
		return ResponseEntity.noContent().build();
	}
}
