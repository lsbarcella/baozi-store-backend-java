package com.example.backend.cliente;

import java.time.LocalDate;

public record ClienteResponse(
	Long id,
	String nome,
	LocalDate clienteDesde
) {
}
