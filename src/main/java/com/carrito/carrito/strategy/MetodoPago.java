package com.carrito.carrito.strategy;

import com.carrito.carrito.model.Pedido;

public interface MetodoPago {

    String pagar(Pedido pedido);

}
