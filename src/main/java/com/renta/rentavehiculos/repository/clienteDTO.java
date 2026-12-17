package com.renta.rentavehiculos.repository;


public class clienteDTO {

    private Integer idCliente;
    private String nombre;
    private String apellido;
    private String telefono;
    
    public clienteDTO(Integer idCliente, String nombre, String apellido, String telefono) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
    }

    public Integer getIdCliente() {
        return idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getTelefono() {
        return telefono;
    }
}