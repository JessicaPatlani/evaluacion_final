package com.renta.rentavehiculos.controller;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.renta.rentavehiculos.entity.tipoVehiculo;
import com.renta.rentavehiculos.repository.tipoVehiculoRepository;

@RestController
@RequestMapping("/tipos-vehiculo")
public class tipoVehiculoController {

    private final tipoVehiculoRepository repository;

    public tipoVehiculoController(tipoVehiculoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<tipoVehiculo> obtenerTipos() {
        return repository.findAll();
    }
}