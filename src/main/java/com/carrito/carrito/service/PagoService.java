package com.carrito.carrito.service;

public interface PagoService {

    String procesarPago(Long pedidoId, String metodo);

}
