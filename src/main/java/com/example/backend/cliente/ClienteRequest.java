package com.example.backend.cliente;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

public record ClienteRequest(
	@NotBlank(message = "O nome do cliente e obrigatorio")
	@Size(max = 120, message = "O nome do cliente deve ter no maximo 120 caracteres")
	String nome,

	@NotNull(message = "A data de cadastro do cliente e obrigatoria")
	@PastOrPresent(message = "A data de cadastro nao pode ser futura")
	LocalDate clienteDesde
) {
}
