//representacion de la BD de postgres
package com.renta.rentavehiculos.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cliente")
public class cliente {

    @Id
    @Column(name = "id_cliente")
        private Integer idCliente;

    @Column(name = "nombre", length = 20)
    private String nombre;

    @Column(name = "apellido", length = 30)
    private String apellido;

    @Column(name = "direccion", length = 50)
    private String direccion;

    @Column(name = "fecha_nac")
    private LocalDate fechaNac;

    @Column(name = "telefono", length = 10)
    private String telefono;

    // Constructor vacío
    public cliente() {
    }

    // Getters y Setters
    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public LocalDate getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(LocalDate fechaNac) {
        this.fechaNac = fechaNac;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
