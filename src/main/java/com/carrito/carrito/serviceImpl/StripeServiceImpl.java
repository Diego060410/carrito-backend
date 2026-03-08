package com.carrito.carrito.serviceImpl;

import com.carrito.carrito.service.StripeService;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import org.springframework.stereotype.Service;

@Service
public class StripeServiceImpl implements StripeService {
    @Override
    public String crearPago(Double monto) {

        try {

            PaymentIntentCreateParams params =
                    PaymentIntentCreateParams.builder()
                            .setAmount((long)(monto * 100))
                            .setCurrency("usd")
                            .build();

            PaymentIntent intent = PaymentIntent.create(params);

            return intent.getId();

        } catch (Exception e){

            throw new RuntimeException(e.getMessage());

        }
    }
}
