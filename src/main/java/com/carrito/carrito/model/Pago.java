package com.carrito.carrito.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String metodo;

    private String transactionId;

    private Double monto;

    @ManyToOne
    private Pedido pedido;
}
