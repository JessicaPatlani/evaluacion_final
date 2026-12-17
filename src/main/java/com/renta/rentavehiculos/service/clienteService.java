//operaciones de negocio
package com.renta.rentavehiculos.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.renta.rentavehiculos.entity.cliente;
import com.renta.rentavehiculos.repository.clienteRepository;

@Service
public class clienteService {
    private final clienteRepository clienteRepository;

    public clienteService(clienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    // Consultar todos los clientes
    public List<cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    // Buscar cliente por ID
    public Optional<cliente> buscarCliente(Integer id) {
        return clienteRepository.findById(id);
    }

    // Registrar cliente
    public cliente guardarCliente(cliente cliente) {
        return clienteRepository.save(cliente);
    }

    // Eliminar cliente
    public void eliminarCliente(Integer id) {
        clienteRepository.deleteById(id);
    }
}