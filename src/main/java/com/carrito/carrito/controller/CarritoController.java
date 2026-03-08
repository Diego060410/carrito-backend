package com.carrito.carrito.controller;

import com.carrito.carrito.dto.AgregarProductoDTO;
import com.carrito.carrito.model.Carrito;
import com.carrito.carrito.service.CarritoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carrito")
@RequiredArgsConstructor
public class CarritoController {
    private final CarritoService carritoService;

    @PostMapping
    public Carrito crearCarrito(){

        return carritoService.crearCarrito();

    }

    @PostMapping("/agregar")
    public Carrito agregarProducto(@RequestBody AgregarProductoDTO dto){

        return carritoService.agregarProducto(
                dto.getCarritoId(),
                dto.getProductoId(),
                dto.getCantidad()
        );

    }

    @PutMapping("/actualizar/{itemId}")
    public Carrito actualizarCantidad(@PathVariable Long itemId,
                                      @RequestParam Integer cantidad){

        return carritoService.actualizarCantidad(itemId,cantidad);

    }

    @DeleteMapping("/eliminar/{itemId}")
    public Carrito eliminar(@PathVariable Long itemId){

        return carritoService.eliminarProducto(itemId);

    }

    @GetMapping("/{id}")
    public Carrito obtener(@PathVariable Long id){

        return carritoService.obtenerCarrito(id);

    }
}
