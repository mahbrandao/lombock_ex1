package com.controleClientes.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.controleClientes.Entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
