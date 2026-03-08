package com.carrito.carrito.serviceImpl;

import com.carrito.carrito.model.Producto;
import com.carrito.carrito.repository.ProductoRepository;
import com.carrito.carrito.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {
    private final ProductoRepository productoRepository;

    @Override
    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    @Override
    public Producto obtener(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    @Override
    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    @Override
    public Producto actualizar(Long id, Producto producto) {

        Producto p = obtener(id);

        p.setNombre(producto.getNombre());
        p.setDescripcion(producto.getDescripcion());
        p.setPrecio(producto.getPrecio());
        p.setStock(producto.getStock());

        return productoRepository.save(p);
    }

    @Override
    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
}
