package com.carrito.carrito.controller;

import com.carrito.carrito.service.StripeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stripe")
@RequiredArgsConstructor
public class StripeController {
    private final StripeService stripeService;

    @PostMapping("/pagar")
    public String pagar(@RequestParam Double monto){

        return stripeService.crearPago(monto);

    }
}
