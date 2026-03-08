package com.carrito.carrito.controller;

import com.carrito.carrito.dto.PagoResponseDTO;
import com.carrito.carrito.service.PagoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pagos")
@RequiredArgsConstructor
public class PagoController {
    private final PagoService pagoService;

    @PostMapping("/{pedidoId}")
    public PagoResponseDTO pagar(@PathVariable Long pedidoId,
                                 @RequestParam String metodo){

        String transaction = pagoService.procesarPago(pedidoId,metodo);

        PagoResponseDTO response = new PagoResponseDTO();

        response.setEstado("PAGADO");
        response.setTransactionId(transaction);
        response.setMensaje("Pago procesado correctamente");

        return response;
    }
}
