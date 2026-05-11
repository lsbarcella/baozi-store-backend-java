package com.example.backend.produto;

import java.math.BigDecimal;

public record ProdutoResponse(
	Long id,
	String nome,
	BigDecimal preco,
	Boolean estoque
) {
}
