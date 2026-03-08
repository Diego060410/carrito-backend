package com.carrito.carrito.controller;

import com.carrito.carrito.model.Pedido;
import com.carrito.carrito.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {
    private final PedidoService pedidoService;

    @PostMapping("/{carritoId}")
    public Pedido generarPedido(@PathVariable Long carritoId){

        return pedidoService.generarPedido(carritoId);

    }
}

