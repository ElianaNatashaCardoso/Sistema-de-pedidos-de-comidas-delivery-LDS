package com.example.demo.service;

import com.example.demo.model.Pedido;
import com.example.demo.repository.PedidoRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import com.example.demo.strategy.pago.*;
import com.example.demo.strategy.delivery.*;

@Service

public class PedidoService {

    private final PedidoRepository repository;

    
    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    // GET ALL
    public List<Pedido> listar() {
        return repository.findAll();
    }

    // GET BY ID
    public Optional<Pedido> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Pedido guardar(Pedido pedido) {

    // STRATEGY PAGO
    PagoStrategy pagoStrategy;

    if (pedido.getMetodoPago().equalsIgnoreCase("tarjeta")) {

        pagoStrategy = new PagoTarjeta();

    } else {

        pagoStrategy = new PagoEfectivo();
    }

    System.out.println(
            pagoStrategy.procesarPago(
                    pedido.getTotal()));

    // STRATEGY DELIVERY
    DeliveryStrategy deliveryStrategy;

    if (pedido.getTipoDelivery().equalsIgnoreCase("moto")) {

        deliveryStrategy = new DeliveryMoto();

    } else {

        deliveryStrategy = new DeliveryRetiroLocal();
    }

    System.out.println(
            deliveryStrategy.procesarDelivery());

    return repository.save(pedido);
}

    // PUT
    public Pedido actualizar(Long id, Pedido pedidoActualizado) {

        Pedido pedido = repository.findById(id).orElse(null);

        if (pedido != null) {

            pedido.setTotal(pedidoActualizado.getTotal());

            pedido.setMetodoPago(
                    pedidoActualizado.getMetodoPago());

            pedido.setTipoDelivery(
                    pedidoActualizado.getTipoDelivery());

            pedido.setCliente(
                    pedidoActualizado.getCliente());

            pedido.setComidas(
                    pedidoActualizado.getComidas());

            return repository.save(pedido);
        }

        return null;
    }

    // DELETE
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}

