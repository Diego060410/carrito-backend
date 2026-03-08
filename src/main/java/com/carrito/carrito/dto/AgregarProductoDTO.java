package com.carrito.carrito.dto;

import lombok.Data;

@Data
public class AgregarProductoDTO {
    private Long carritoId;

    private Long productoId;

    private Integer cantidad;

}
