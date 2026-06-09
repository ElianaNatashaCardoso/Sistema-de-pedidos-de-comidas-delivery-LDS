package com.example.demo.service;

import com.example.demo.model.Cliente;
import com.example.demo.repository.ClienteRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }


//GET ALL 
public List<Cliente> listar() {
    return repository.findAll();
}

// GET BY ID
    public Optional<Cliente> buscarPorId(Long id) {
        return repository.findById(id);
    }

    // POST
    public Cliente guardar(Cliente cliente) {
        return repository.save(cliente);
    }

    // PUT
    public Cliente actualizar(Long id, Cliente clienteActualizado) {

        Cliente cliente = repository.findById(id).orElse(null);

        if (cliente != null) {

            cliente.setNombre(clienteActualizado.getNombre());
            cliente.setDireccion(clienteActualizado.getDireccion());
            cliente.setTelefono(clienteActualizado.getTelefono());

            return repository.save(cliente);
        }

        return null;
    }

    // DELETE
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}