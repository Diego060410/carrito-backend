package com.carrito.carrito.repository;

import com.carrito.carrito.model.ItemCarrito;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemCarritoRepository extends JpaRepository<ItemCarrito,Long> {
}
