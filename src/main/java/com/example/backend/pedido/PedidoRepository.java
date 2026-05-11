package com.example.backend.pedido;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

	@Override
	@EntityGraph(attributePaths = {"cliente", "produto"})
	java.util.Optional<Pedido> findById(Long id);

	@Override
	@EntityGraph(attributePaths = {"cliente", "produto"})
	java.util.List<Pedido> findAll();
}
