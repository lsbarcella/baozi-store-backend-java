package com.example.backend.produto;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.shared.ResourceNotFoundException;

@Service
public class ProdutoService {

	private final ProdutoRepository produtoRepository;

	public ProdutoService(ProdutoRepository produtoRepository) {
		this.produtoRepository = produtoRepository;
	}

	@Transactional
	public ProdutoResponse criar(ProdutoRequest request) {
		Produto produto = new Produto();
		produto.setNome(request.nome());
		produto.setPreco(request.preco());
		produto.setEstoque(request.estoque());

		return ProdutoMapper.toResponse(produtoRepository.save(produto));
	}

	@Transactional(readOnly = true)
	public ProdutoResponse buscarPorId(Long id) {
		return ProdutoMapper.toResponse(buscaEntidade(id));
	}

	@Transactional(readOnly = true)
	public List<ProdutoResponse> listarTodos() {
		return produtoRepository.findAll()
			.stream()
			.map(ProdutoMapper::toResponse)
			.toList();
	}

	@Transactional
	public void apagar(Long id) {
		Produto produto = buscaEntidade(id);
		produtoRepository.delete(produto);
	}

	@Transactional(readOnly = true)
	public Produto buscaEntidade(Long id) {
		return produtoRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException("Produto com id " + id + " nao foi encontrado"));
	}
}
