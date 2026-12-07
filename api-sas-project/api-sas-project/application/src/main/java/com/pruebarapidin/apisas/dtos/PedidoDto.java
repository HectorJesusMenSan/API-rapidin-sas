package com.pruebarapidin.apisas.dtos;

public class PedidoDto {

    private Integer identificador;
    private String descripcionDePedido;
    private Integer costoDePedido;

    public PedidoDto() {
    }

    public Integer getIdentificador() {
        return identificador;
    }

    public void setIdentificador(Integer identificador) {
        this.identificador = identificador;
    }

    public String getDescripcionDePedido() {
        return descripcionDePedido;
    }

    public void setDescripcionDePedido(String descripcionDePedido) {
        this.descripcionDePedido = descripcionDePedido;
    }

    public Integer getCostoDePedido() {
        return costoDePedido;
    }

    public void setCostoDePedido(Integer costoDePedido) {
        this.costoDePedido = costoDePedido;
    }
}