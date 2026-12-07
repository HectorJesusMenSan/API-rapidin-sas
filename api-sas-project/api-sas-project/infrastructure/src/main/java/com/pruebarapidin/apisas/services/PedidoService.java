package com.pruebarapidin.apisas.services;

import com.pruebarapidin.apisas.dtos.PedidoDto;
import com.pruebarapidin.apisas.dtos.PedidoDtoDeCreacion;
import com.pruebarapidin.apisas.mappings.PedidoMapper;
import com.pruebarapidin.apisas.models.Pedido;
import com.pruebarapidin.apisas.repositories.IPedidoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class PedidoService implements IPedidoService{
    private final IPedidoRepository pedidoRepository;
    private final PedidoMapper pedidoMapper;

    public PedidoService(IPedidoRepository pedidoRepository, PedidoMapper pedidoMapper) {
        this.pedidoRepository = pedidoRepository;
        this.pedidoMapper = pedidoMapper;
    }

    @Override
    public List<PedidoDto> obtenerTodos() {
        List<Pedido> pedidosDeLaBase = pedidoRepository.findAll();
        List<PedidoDto> pedidosParaDevolver = new ArrayList<>();

        for (Pedido pedidoActual : pedidosDeLaBase) {
            pedidosParaDevolver.add(pedidoMapper.convertirADto(pedidoActual));
        }

        return pedidosParaDevolver;
    }

    @Override
    public PedidoDto crearPedido(PedidoDtoDeCreacion pedidoDtoDeCreacion) {
        Pedido pedidoNuevo = pedidoMapper.convertirAEntidad(pedidoDtoDeCreacion);
        Pedido pedidoGuardado = pedidoRepository.save(pedidoNuevo);
        return pedidoMapper.convertirADto(pedidoGuardado);
    }

    @Override
    public PedidoDto modificarPedido(PedidoDtoDeCreacion pedidoDtoDeCreacion, Integer id) {
        Pedido pedidoExistente = pedidoRepository.findById(id).orElse(null);

        if (pedidoExistente == null) {
            return null;
        }

        pedidoMapper.actualizarEntidad(pedidoExistente, pedidoDtoDeCreacion);
        Pedido pedidoGuardado = pedidoRepository.save(pedidoExistente);

        return pedidoMapper.convertirADto(pedidoGuardado);
    }

    @Override
    public Boolean eliminarPedido(Integer id) {
        if (!pedidoRepository.existsById(id)) {
            return false;
        }

        pedidoRepository.deleteById(id);
        return true;
    }
}
