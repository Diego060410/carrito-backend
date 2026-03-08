package com.carrito.carrito.serviceImpl;

import com.carrito.carrito.model.*;
import com.carrito.carrito.repository.*;
import com.carrito.carrito.service.CarritoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CarritoServiceImpl implements CarritoService {
    private final CarritoRepository carritoRepository;
    private final ProductoRepository productoRepository;
    private final ItemCarritoRepository itemRepository;

    @Override
    public Carrito crearCarrito() {

        Carrito carrito = new Carrito();
        carrito.setTotal(0.0);

        return carritoRepository.save(carrito);
    }

    @Override
    public Carrito agregarProducto(Long carritoId, Long productoId, Integer cantidad) {

        Carrito carrito = carritoRepository.findById(carritoId).orElseThrow();

        Producto producto = productoRepository.findById(productoId).orElseThrow();

        ItemCarrito item = new ItemCarrito();

        item.setProducto(producto);
        item.setCarrito(carrito);
        item.setCantidad(cantidad);

        double subtotal = producto.getPrecio() * cantidad;

        item.setSubtotal(subtotal);

        itemRepository.save(item);

        recalcularTotal(carrito);

        return carritoRepository.save(carrito);
    }

    @Override
    public Carrito actualizarCantidad(Long itemId, Integer cantidad) {

        ItemCarrito item = itemRepository.findById(itemId).orElseThrow();

        item.setCantidad(cantidad);

        double subtotal = item.getProducto().getPrecio() * cantidad;

        item.setSubtotal(subtotal);

        itemRepository.save(item);

        Carrito carrito = item.getCarrito();

        recalcularTotal(carrito);

        return carritoRepository.save(carrito);
    }

    @Override
    public Carrito eliminarProducto(Long itemId) {

        ItemCarrito item = itemRepository.findById(itemId).orElseThrow();

        Carrito carrito = item.getCarrito();

        itemRepository.delete(item);

        recalcularTotal(carrito);

        return carritoRepository.save(carrito);
    }

    @Override
    public Carrito obtenerCarrito(Long carritoId) {

        return carritoRepository.findById(carritoId).orElseThrow();

    }

    private void recalcularTotal(Carrito carrito){

        double total = carrito.getItems()
                .stream()
                .mapToDouble(ItemCarrito::getSubtotal)
                .sum();

        carrito.setTotal(total);

    }
}
