package com.carrito.carrito.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double total;

    @Enumerated(EnumType.STRING)
    private EstadoPedido estado;

}
