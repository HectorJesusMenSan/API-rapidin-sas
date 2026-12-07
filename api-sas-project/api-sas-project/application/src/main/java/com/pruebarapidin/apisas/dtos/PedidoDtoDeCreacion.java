package com.pruebarapidin.apisas.dtos;

public class PedidoDtoDeCreacion {

    private String descripcion;
    private Integer costo;

    public PedidoDtoDeCreacion() {
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getCosto() {
        return costo;
    }

    public void setCosto(Integer costo) {
        this.costo = costo;
    }
}