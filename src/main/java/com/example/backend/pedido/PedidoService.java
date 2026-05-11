package com.example.backend.pedido;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.cliente.ClienteService;
import com.example.backend.produto.ProdutoService;
import com.example.backend.shared.ResourceNotFoundException;

@Service
public class PedidoService {

	private final PedidoRepository pedidoRepository;
	private final ClienteService clienteService;
	private final ProdutoService produtoService;

	public PedidoService(
		PedidoRepository pedidoRepository,
		ClienteService clienteService,
		ProdutoService produtoService
	) {
		this.pedidoRepository = pedidoRepository;
		this.clienteService = clienteService;
		this.produtoService = produtoService;
	}

	@Transactional
	public PedidoResponse criar(PedidoRequest request) {
		Pedido pedido = new Pedido();
		pedido.setCliente(clienteService.buscaEntidade(request.clienteId()));
		pedido.setProduto(produtoService.buscaEntidade(request.produtoId()));
		pedido.setQuantidade(request.quantidade());

		return PedidoMapper.toResponse(pedidoRepository.save(pedido));
	}

	@Transactional(readOnly = true)
	public PedidoResponse buscarPorId(Long id) {
		return PedidoMapper.toResponse(buscaEntidade(id));
	}

	@Transactional(readOnly = true)
	public List<PedidoResponse> listarTodos() {
		return pedidoRepository.findAll()
			.stream()
			.map(PedidoMapper::toResponse)
			.toList();
	}

	@Transactional
	public void apagar(Long id) {
		Pedido pedido = buscaEntidade(id);
		pedidoRepository.delete(pedido);
	}

	@Transactional(readOnly = true)
	public Pedido buscaEntidade(Long id) {
		return pedidoRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException("Pedido com id " + id + " nao foi encontrado"));
	}
}
