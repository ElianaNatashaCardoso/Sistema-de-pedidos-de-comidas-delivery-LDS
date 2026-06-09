package com.example.demo.strategy.pago;

@org.springframework.stereotype.Component("efectivo")

public class PagoEfectivo implements PagoStrategy {

    @Override
    public String procesarPago(Double total) {

        return "Pago en efectivo realizado. Total:" + total;
    }


}
