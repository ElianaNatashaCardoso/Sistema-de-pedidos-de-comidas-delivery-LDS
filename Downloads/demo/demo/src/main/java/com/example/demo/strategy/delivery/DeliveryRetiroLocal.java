package com.example.demo.strategy.delivery;

@org.springframework.stereotype.Component("retiro")

public class DeliveryRetiroLocal implements DeliveryStrategy {

    @Override 
    public String procesarDelivery() {

        return "Pedido preparado para retirar en local.";
    }

}
