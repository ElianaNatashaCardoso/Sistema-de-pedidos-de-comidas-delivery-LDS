package com.example.demo.controller;

import com.example.demo.model.Comida;
import com.example.demo.service.ComidaService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/comidas")
@CrossOrigin(origins = "*")
public class ComidaController {

    private final ComidaService service;

    // CONSTRUCTOR
    public ComidaController(ComidaService service) {
        this.service = service;
    }

    // GET ALL
    @GetMapping
    public List<Comida> listar() {
        return service.listar();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Optional<Comida> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    // POST
    @PostMapping
    public Comida guardar(@RequestBody Comida comida) {
        return service.guardar(comida);
    }

    // PUT
    @PutMapping("/{id}")
    public Comida actualizar(@PathVariable Long id,
                             @RequestBody Comida comida) {
        return service.actualizar(id, comida);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    // STRATEGY PEDIDOS
    @GetMapping("/{id}/procesar")
    public String procesarPedido(
            @PathVariable Long id, 
            @RequestParam String delivery, 
            @RequestParam String pago) {
        return service.procesarPedidoCompleto(id, delivery, pago);
    }
}