package com.carrito.carrito.repository;

import com.carrito.carrito.model.Pago;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PagoRepository extends JpaRepository<Pago,Long> {
}
