package com.example.demo.strategy.pago;

@org.springframework.stereotype.Component("tarjeta")


public class PagoTarjeta implements PagoStrategy {

    @Override
    public String procesarPago(Double total) {

        return "Pago con tarjetaq realizado.Total: " + total;
    }
}
