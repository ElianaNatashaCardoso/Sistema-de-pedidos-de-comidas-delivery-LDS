package com.example.demo.service;

import com.example.demo.model.Comida;
import com.example.demo.repository.ComidaRepository;
import com.example.demo.strategy.delivery.DeliveryStrategy;
import com.example.demo.strategy.pago.PagoStrategy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service

public class ComidaService {

    private final ComidaRepository repository;

    @Autowired
    private Map<String, DeliveryStrategy> estrategiasDelivery;

    @Autowired
    private Map<String, PagoStrategy> estrategiasPago;



    public ComidaService(ComidaRepository repository) {
        this.repository = repository;
    }

    // GET ALL
    public List<Comida> listar() {
        return repository.findAll();
    }

    // GET BY ID
    public Optional<Comida> buscarPorId(Long id) {
        return repository.findById(id);
    }

    // POST
    public Comida guardar(Comida comida) {
        return repository.save(comida);
    }

    // PUT
    public Comida actualizar(Long id, Comida comidaActualizada) {
        Comida comida = repository.findById(id).orElse(null);

        if(comida !=null) {
            comida.setNombre(comidaActualizada.getNombre());
            comida.setPrecio(comidaActualizada.getPrecio());
            comida.setCategoria(comidaActualizada.getCategoria());

        return repository.save(comida);

    }

        return null;
    }

    // DELETE
    public void eliminar(Long id) {
        repository.deleteById(id);
    }


        

// 2. NUEVO MÉTODO STRATEGY: Procesa el pedido
    public String procesarPedidoCompleto(Long idComida, String tipoDelivery, String tipoPago) {
        // Buscamos la comida para saber el precio real
        Comida comida = repository.findById(idComida).orElse(null);
        if (comida == null) {
            return "Comida no encontrada";
        }

        // Elegimos la estrategia de envío según lo que pida el usuario ("moto" o "retiro")
        DeliveryStrategy delivery = estrategiasDelivery.getOrDefault(tipoDelivery, estrategiasDelivery.get("retiro"));
        
        // Elegimos la estrategia de pago ("efectivo" o "tarjeta")
        PagoStrategy pago = estrategiasPago.getOrDefault(tipoPago, estrategiasPago.get("efectivo"));

        // Ejecutamos 
        String resultadoDelivery = delivery.procesarDelivery();
        String resultadoPago = pago.procesarPago(comida.getPrecio());

        // Devolvemos el texto con el combo armado
        return "Resultado: [" + resultadoDelivery + "] - [" + resultadoPago + "]";
    }
}



