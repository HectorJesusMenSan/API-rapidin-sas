package com.pruebarapidin.apisas.controllers;

import com.pruebarapidin.apisas.dtos.PedidoDto;
import com.pruebarapidin.apisas.dtos.PedidoDtoDeCreacion;
import com.pruebarapidin.apisas.services.IPedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final IPedidoService pedidoService;

    public PedidoController(IPedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public ResponseEntity<?>obtenerTodos() {
        List<PedidoDto> pedidos;
        pedidos = pedidoService.obtenerTodos();
        if (pedidos.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontraron pedidos");
        }
        return ResponseEntity.ok(pedidos);
    }

    @PostMapping("/crearPedido")
    public  ResponseEntity<?>crearPedido(@RequestBody PedidoDtoDeCreacion pedido){
        PedidoDto pedidoCreado = pedidoService.crearPedido(pedido);
        if (pedidoCreado.toString().isEmpty()){
            ResponseEntity.internalServerError();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoCreado);
    }


    @PatchMapping("/modificarPedido/{id}")
    public ResponseEntity<?> modificarPedido(@PathVariable Integer id, @RequestBody PedidoDtoDeCreacion pedido ){
        PedidoDto pedidoModificado = pedidoService.modificarPedido(pedido, id);
        if (pedidoModificado.toString().isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("no se piudo actualizar el pedido");

        }
        return ResponseEntity.ok("Se actualizo el pedido " + pedidoModificado.getIdentificador());
    }


    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminarPedido(@PathVariable Integer id) {
        Boolean seElimino = pedidoService.eliminarPedido(id);

        if (seElimino) {
            return ResponseEntity.status(HttpStatus.OK).body("El pedido " + id + " se eliminó");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El pedido " + id + " no se encontró");
    }


}