package com.pruebarapidin.apisas.services;

import com.pruebarapidin.apisas.dtos.PedidoDto;
import com.pruebarapidin.apisas.dtos.PedidoDtoDeCreacion;

import java.util.List;

public interface IPedidoService {

    List<PedidoDto> obtenerTodos();

    PedidoDto crearPedido(PedidoDtoDeCreacion pedido);

    PedidoDto modificarPedido(PedidoDtoDeCreacion pedidoDtoDeCreacion, Integer id);

    Boolean eliminarPedido(Integer id);
}