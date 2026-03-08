package com.carrito.carrito.strategyImpl;

import com.carrito.carrito.model.Pedido;
import com.carrito.carrito.model.EstadoPedido;
import com.carrito.carrito.strategy.MetodoPago;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component("tarjeta")
public class PagoTarjetaSimulado implements MetodoPago {

    @Override
    public String pagar(Pedido pedido) {

        if(pedido.getTotal() <= 0){
            throw new RuntimeException("Monto inválido");
        }

        String transaction = UUID.randomUUID().toString();

        pedido.setEstado(EstadoPedido.PAGADO);

        return transaction;
    }
}