//acceder a la BD
package com.renta.rentavehiculos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.renta.rentavehiculos.entity.cliente;

public interface clienteRepository extends JpaRepository<cliente, Integer> {

    @Query("""
        SELECT new com.renta.rentavehiculos.repository.clienteDTO(
            c.idCliente,
            c.nombre,
            c.apellido,
            c.telefono
        )
        FROM cliente c
    """)
    List<clienteDTO> obtenerTodosLosClientes();
}