package com.carrito.carrito.serviceImpl;

import com.carrito.carrito.model.Carrito;
import com.carrito.carrito.model.EstadoPedido;
import com.carrito.carrito.model.Pedido;
import com.carrito.carrito.repository.CarritoRepository;
import com.carrito.carrito.repository.PedidoRepository;
import com.carrito.carrito.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {
    private final CarritoRepository carritoRepository;

    private final PedidoRepository pedidoRepository;

    @Override
    public Pedido generarPedido(Long carritoId) {

        Carrito carrito = carritoRepository.findById(carritoId)
                .orElseThrow();

        Pedido pedido = new Pedido();

        pedido.setTotal(carrito.getTotal());

        pedido.setEstado(EstadoPedido.PENDIENTE);

        return pedidoRepository.save(pedido);
    }
}
