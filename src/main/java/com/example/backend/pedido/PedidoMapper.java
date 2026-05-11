package com.example.backend.pedido;

public final class PedidoMapper {

	private PedidoMapper() {
	}

	public static PedidoResponse toResponse(Pedido pedido) {
		return new PedidoResponse(
			pedido.getId(),
			pedido.getCliente().getId(),
			pedido.getCliente().getNome(),
			pedido.getProduto().getId(),
			pedido.getProduto().getNome(),
			pedido.getQuantidade()
		);
	}
}
