package com.pruebarapidin.apisas.repositories;

import com.pruebarapidin.apisas.models.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPedidoRepository extends JpaRepository<Pedido, Integer> {
}