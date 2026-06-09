package com.example.demo.model;

import jakarta.persistence.*;

import java.util.List;


@Entity

public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double total;

    private String metodoPago;

    private String tipoDelivery;

    @ManyToMany
    private List<Comida> comidas;

    @ManyToOne
    private Cliente cliente;


    public Pedido() {

    }

    public Pedido(Long id, Double total, String metodoPago, String tipoDelivery, List<Comida> comidas) {
        this.id = id;
        this.total = total;
        this.metodoPago = metodoPago;
        this.tipoDelivery = tipoDelivery;
        this.comidas = comidas;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getTipoDelivery() {
        return tipoDelivery;
    }

    public void setTipoDelivery(String tipoDelivery) {
        this.tipoDelivery = tipoDelivery;
    }
    
    public Cliente getCliente(){
        return cliente;
    }
    
    public void setCliente(Cliente cliente){
        this.cliente = cliente;
    }
    
    public List<Comida> getComidas() {
        return comidas;
    }

    public void setComidas(List<Comida> comidas) {
        this.comidas = comidas;
    }

    
}
