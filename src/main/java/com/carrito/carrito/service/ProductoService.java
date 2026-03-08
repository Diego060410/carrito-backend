package com.carrito.carrito.service;

import com.carrito.carrito.model.Producto;

import java.util.List;

public interface ProductoService {
    List<Producto> listar();

    Producto obtener(Long id);

    Producto guardar(Producto producto);

    Producto actualizar(Long id, Producto producto);

    void eliminar(Long id);
}
