package com.example.demo.controller;

import com.example.demo.model.Pedido;
import com.example.demo.service.PedidoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pedidos")

public class PedidoController {

    private final PedidoService service;

    // CONSTRUCTOR
    public PedidoController(PedidoService service) {
        this.service = service;
    }

    // GET ALL
    @GetMapping
    public List<Pedido> listar() {
        return service.listar();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Optional<Pedido> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    // POST
    @PostMapping
    public Pedido guardar(@RequestBody Pedido pedido) {
        return service.guardar(pedido);
    }

    // PUT
    @PutMapping("/{id}")
    public Pedido actualizar(@PathVariable Long id,
                              @RequestBody Pedido pedido) {

        return service.actualizar(id, pedido);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}