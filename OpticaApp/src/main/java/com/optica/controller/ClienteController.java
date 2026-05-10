package com.optica.controller;

import com.optica.model.Cliente;
import com.optica.repository.ClienteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Controlador REST para la gestión de clientes. Expone endpoints para
 * operaciones CRUD sobre la entidad Cliente.
 *
 * @author TuNombre
 * @version 1.0
 */
@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*")
public class ClienteController {

    private final ClienteRepository repository;

    /**
     * Constructor con inyección de dependencia.
     *
     * @param repository Repositorio JPA para clientes
     */
    public ClienteController(ClienteRepository repository) {
        this.repository = repository;
    }

    /**
     * Obtiene todos los clientes registrados.
     *
     * @return Lista de clientes en formato JSON
     */
    @GetMapping
    public List<Cliente> listar() {
        return repository.findAll();
    }

    /**
     * Crea un nuevo cliente en el sistema.
     *
     * @param cliente Datos del cliente a crear
     * @return Cliente creado con código HTTP 201
     */
    @PostMapping
    public ResponseEntity<Cliente> crear(@RequestBody Cliente cliente) {
        Cliente nuevoCliente = repository.save(cliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoCliente);
    }

    /**
     * Elimina un cliente por su ID.
     *
     * @param id Identificador del cliente
     * @return Respuesta HTTP 204 si se elimina correctamente
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
