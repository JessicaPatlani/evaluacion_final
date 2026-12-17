package com.renta.rentavehiculos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.renta.rentavehiculos.entity.tipoVehiculo;

public interface tipoVehiculoRepository
        extends JpaRepository<tipoVehiculo, Integer> {

}
