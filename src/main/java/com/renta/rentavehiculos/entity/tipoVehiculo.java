package com.renta.rentavehiculos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tipo_vehiculo")
public class tipoVehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipoveh")
    private Integer id_tipoVeh;

    @Column(name = "nombre_tipo")
    private String nombre_tipo;

    public Integer getId_tipoVeh() {
        return id_tipoVeh;
    }

    public String getNombre_tipo() {
        return nombre_tipo;
    }
}