package com.carrito.carrito.service;

import com.carrito.carrito.model.Pedido;

public interface PedidoService {
    Pedido generarPedido(Long carritoId);
}
