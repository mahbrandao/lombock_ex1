package com.controleClientes.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.controleClientes.Entity.Cliente;
import com.controleClientes.Repository.ClienteRepository;

@Service
public class ClienteService {

	private final ClienteRepository clienteRepository;

	public ClienteService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}

	public List<Cliente> buscarTodasClientes() {
		return clienteRepository.findAll();
	}

	public Cliente buscarClientePorId(Long id) {
		return clienteRepository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrada"));
	}

	public Cliente salvarCliente(Cliente cliente) {
		return clienteRepository.save(cliente);
	}

	public Cliente alterarCliente(Long id, Cliente alterarT) {
		Optional<Cliente> existeCliente = clienteRepository.findById(id);
		if (existeCliente.isPresent()) {
			Cliente cliente = existeCliente.get();
			BeanUtils.copyProperties(alterarT, cliente, "id");
			return clienteRepository.save(cliente);
		}
		return null;
	}

	public boolean apagarCliente(Long id) {
		Optional<Cliente> existeCliente = clienteRepository.findById(id);
		if (existeCliente.isPresent()) {
			clienteRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
