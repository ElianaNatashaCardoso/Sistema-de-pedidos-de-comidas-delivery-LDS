package com.example.demo.strategy.delivery;

@org.springframework.stereotype.Component("moto")

public class DeliveryMoto implements DeliveryStrategy {
    @Override
    public String procesarDelivery() {

        return "Delivery en moto enviado.";
    }

}
