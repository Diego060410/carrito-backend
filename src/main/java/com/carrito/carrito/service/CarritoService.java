package com.carrito.carrito.service;

import com.carrito.carrito.model.Carrito;

public interface CarritoService {
    Carrito crearCarrito();

    Carrito agregarProducto(Long carritoId, Long productoId, Integer cantidad);

    Carrito actualizarCantidad(Long itemId, Integer cantidad);

    Carrito eliminarProducto(Long itemId);

    Carrito obtenerCarrito(Long carritoId);

}
