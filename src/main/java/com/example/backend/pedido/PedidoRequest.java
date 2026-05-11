package com.example.backend.pedido;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record PedidoRequest(
	@NotNull(message = "O clienteId e obrigatorio")
	Long clienteId,

	@NotNull(message = "O produtoId e obrigatorio")
	Long produtoId,

	@NotNull(message = "A quantidade e obrigatoria")
	@Min(value = 1, message = "A quantidade deve ser maior que zero")
	Integer quantidade
) {
}
