package com.example.backend.cliente;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.shared.ResourceNotFoundException;

@Service
public class ClienteService {

	private final ClienteRepository clienteRepository;

	public ClienteService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}

	@Transactional
	public ClienteResponse criar(ClienteRequest request) {
		Cliente cliente = new Cliente();
		cliente.setNome(request.nome());
		cliente.setClienteDesde(request.clienteDesde());

		return ClienteMapper.toResponse(clienteRepository.save(cliente));
	}

	@Transactional(readOnly = true)
	public ClienteResponse buscarPorId(Long id) {
		return ClienteMapper.toResponse(buscaEntidade(id));
	}

	@Transactional(readOnly = true)
	public List<ClienteResponse> listarTodos() {
		return clienteRepository.findAll()
			.stream()
			.map(ClienteMapper::toResponse)
			.toList();
	}

	@Transactional
	public void apagar(Long id) {
		Cliente cliente = buscaEntidade(id);
		clienteRepository.delete(cliente);
	}

	@Transactional(readOnly = true)
	public Cliente buscaEntidade(Long id) {
		return clienteRepository.findById(id)
			.orElseThrow(() -> new ResourceNotFoundException("Cliente com id " + id + " nao foi encontrado"));
	}
}
