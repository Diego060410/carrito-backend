package com.carrito.carrito.serviceImpl;

import com.carrito.carrito.model.*;
import com.carrito.carrito.repository.*;
import com.carrito.carrito.service.PagoService;
import com.carrito.carrito.strategy.MetodoPago;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class PagoServiceImpl implements PagoService {
    private final PedidoRepository pedidoRepository;

    private final PagoRepository pagoRepository;

    private final Map<String, MetodoPago> metodosPago;

    @Override
    public String procesarPago(Long pedidoId, String metodo) {

        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow();

        if(pedido.getTotal() <= 0){

            pedido.setEstado(EstadoPedido.RECHAZADO);

            pedidoRepository.save(pedido);

            throw new RuntimeException("Monto inválido");

        }

        MetodoPago estrategia = metodosPago.get(metodo);

        String transaction = estrategia.pagar(pedido);

        Pago pago = new Pago();

        pago.setMetodo(metodo);

        pago.setMonto(pedido.getTotal());

        pago.setTransactionId(transaction);

        pago.setPedido(pedido);

        pagoRepository.save(pago);

        pedido.setEstado(EstadoPedido.PAGADO);

        pedidoRepository.save(pedido);

        return transaction;
    }
}
