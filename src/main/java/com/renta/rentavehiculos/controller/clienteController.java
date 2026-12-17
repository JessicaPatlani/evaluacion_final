
//consulta de los datos
package com.renta.rentavehiculos.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.renta.rentavehiculos.repository.clienteDTO;
import com.renta.rentavehiculos.repository.clienteRepository;

@RestController
@RequestMapping("/clientes")
public class clienteController {

    private final clienteRepository clienteRepository;

    public clienteController(clienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @GetMapping
    public List<clienteDTO> obtenerClientes() {
        return clienteRepository.obtenerTodosLosClientes();
    }
}