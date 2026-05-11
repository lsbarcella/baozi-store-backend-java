package com.example.backend.produto;

public final class ProdutoMapper {

	private ProdutoMapper() {
	}

	public static ProdutoResponse toResponse(Produto produto) {
		return new ProdutoResponse(
			produto.getId(),
			produto.getNome(),
			produto.getPreco(),
			produto.getEstoque()
		);
	}
}
