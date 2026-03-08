package com.carrito.carrito.dto;

import lombok.Data;

@Data
public class PagoResponseDTO {
    private String estado;

    private String transactionId;

    private Double monto;

    private String mensaje;
}
