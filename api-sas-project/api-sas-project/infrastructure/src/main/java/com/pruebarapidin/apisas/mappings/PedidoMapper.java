package com.pruebarapidin.apisas.mappings;

import com.pruebarapidin.apisas.dtos.PedidoDto;
import com.pruebarapidin.apisas.dtos.PedidoDtoDeCreacion;
import com.pruebarapidin.apisas.models.Pedido;
import org.springframework.stereotype.Component;

@Component
public class PedidoMapper {

    public PedidoDto convertirADto(Pedido pedido) {
        PedidoDto pedidoDto = new PedidoDto();
        pedidoDto.setIdentificador(pedido.getId());
        pedidoDto.setDescripcionDePedido(pedido.getDescripcion());
        pedidoDto.setCostoDePedido(pedido.getCosto());
        return pedidoDto;
    }

    public Pedido convertirAEntidad(PedidoDtoDeCreacion pedidoDtoDeCreacion) {
        Pedido pedido = new Pedido();
        pedido.setDescripcion(pedidoDtoDeCreacion.getDescripcion());
        pedido.setCosto(pedidoDtoDeCreacion.getCosto());
        return pedido;
    }

    public void actualizarEntidad(Pedido pedido, PedidoDtoDeCreacion pedidoDtoDeCreacion) {
        pedido.setDescripcion(pedidoDtoDeCreacion.getDescripcion());
        pedido.setCosto(pedidoDtoDeCreacion.getCosto());
    }
}