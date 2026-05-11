package com.example.backend;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.cliente.ClienteRequest;
import com.example.backend.cliente.ClienteResponse;
import com.example.backend.cliente.ClienteService;
import com.example.backend.pedido.PedidoRequest;
import com.example.backend.pedido.PedidoResponse;
import com.example.backend.pedido.PedidoService;
import com.example.backend.produto.ProdutoRequest;
import com.example.backend.produto.ProdutoResponse;
import com.example.backend.produto.ProdutoService;
import com.example.backend.shared.ResourceNotFoundException;

@SpringBootTest
@Transactional
class BaoziStoreServiceIntegrationTests {

	@Autowired
	private ProdutoService produtoService;

	@Autowired
	private ClienteService clienteService;

	@Autowired
	private PedidoService pedidoService;

	@Test
	void deveCriarEListarProduto() {
		ProdutoResponse produto = produtoService.criar(
			new ProdutoRequest("Baozi Tradicional", new BigDecimal("12.50"), true)
		);

		assertTrue(produto.id() > 0);
		assertEquals("Baozi Tradicional", produto.nome());
		assertEquals(1, produtoService.listarTodos().size());
	}

	@Test
	void deveCriarPedidoComClienteEProdutoExistentes() {
		ClienteResponse cliente = clienteService.criar(
			new ClienteRequest("Ana", LocalDate.of(2024, 3, 10))
		);
		ProdutoResponse produto = produtoService.criar(
			new ProdutoRequest("Baozi de Porco", new BigDecimal("15.00"), true)
		);

		PedidoResponse pedido = pedidoService.criar(
			new PedidoRequest(cliente.id(), produto.id(), 3)
		);

		assertTrue(pedido.id() > 0);
		assertEquals(cliente.id(), pedido.clienteId());
		assertEquals(produto.id(), pedido.produtoId());
		assertEquals(3, pedido.quantidade());
	}

	@Test
	void deveApagarProdutoExistente() {
		ProdutoResponse produto = produtoService.criar(
			new ProdutoRequest("Baozi Vegano", new BigDecimal("13.75"), true)
		);

		produtoService.apagar(produto.id());

		assertFalse(produtoService.listarTodos().stream().anyMatch(item -> item.id().equals(produto.id())));
		assertThrows(ResourceNotFoundException.class, () -> produtoService.buscarPorId(produto.id()));
	}
}
