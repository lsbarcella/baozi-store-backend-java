package com.example.backend.produto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProdutoRequest(
	@NotBlank(message = "O nome do produto e obrigatorio")
	@Size(max = 120, message = "O nome do produto deve ter no maximo 120 caracteres")
	String nome,

	@NotNull(message = "O preco e obrigatorio")
	@DecimalMin(value = "0.01", message = "O preco deve ser maior que zero")
	BigDecimal preco,

	@NotNull(message = "O estoque e obrigatorio")
	Boolean estoque
) {
}
