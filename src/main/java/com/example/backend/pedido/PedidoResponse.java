package com.example.backend.pedido;

public record PedidoResponse(
	Long id,
	Long clienteId,
	String clienteNome,
	Long produtoId,
	String produtoNome,
	Integer quantidade
) {
}
