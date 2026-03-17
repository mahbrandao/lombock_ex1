package com.controleClientes.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.controleClientes.Entity.Cliente;
import com.controleClientes.Service.ClienteService;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

	@Autowired
	private ClienteService clienteService;

	public ClienteController(ClienteService produtoService) {
		this.clienteService = produtoService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Cliente> buscarClienteId(@PathVariable Long id) {
		Cliente cliente = clienteService.buscarClientePorId(id);
		if (cliente != null) {
			return ResponseEntity.ok(cliente);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Cliente>> buscarTodasClientes() {
	    List<Cliente> clientes = clienteService.buscarTodasClientes();
	    return ResponseEntity.ok(clientes);
	}

	@PostMapping("/")
	public ResponseEntity<Cliente> salvaProduto(@RequestBody Cliente clientees) {
		Cliente saveClientees = clienteService.salvarCliente(clientees);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveClientees);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Cliente> alteraProdutos(@PathVariable Long id, @RequestBody Cliente cliente) {
		Cliente atualizaCliente = clienteService.alterarCliente(id, cliente);
		if (atualizaCliente != null) {
			return ResponseEntity.ok(atualizaCliente); // Retorna o produto atualizado
		} else {
			return ResponseEntity.notFound().build(); // Retorna 404 se o produto não for encontrado
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Cliente> apagaCliente(@PathVariable Long id) {
		boolean apagaCliente = clienteService.apagarCliente(id);
		if (apagaCliente) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); // Retorna 204 No Content
		} else {
			return ResponseEntity.notFound().build(); // Retorna 404 se o produto não for encontrado
		}
	}
}
