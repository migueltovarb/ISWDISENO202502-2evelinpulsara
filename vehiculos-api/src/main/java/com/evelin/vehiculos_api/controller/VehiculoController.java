package com.evelin.vehiculos_api.controller;

import com.evelin.vehiculos_api.model.Vehiculo;
import com.evelin.vehiculos_api.service.VehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/vehiculos")
@CrossOrigin(origins = "*")
public class VehiculoController {

    @Autowired
    private VehiculoService service;

    @GetMapping
    public List<Vehiculo> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehiculo> obtener(@PathVariable Long id) {
        return service.buscarPorNumeroId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Vehiculo crear(@RequestBody Vehiculo vehiculo) {
        return service.guardar(vehiculo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehiculo> actualizar(@PathVariable Long id, @RequestBody Vehiculo vehiculoActualizado) {
        return service.buscarPorNumeroId(id)
                .map(vehiculoExistente -> {
                    vehiculoExistente.setMarca(vehiculoActualizado.getMarca());
                    vehiculoExistente.setModelo(vehiculoActualizado.getModelo());
                    vehiculoExistente.setAnio(vehiculoActualizado.getAnio());
                    vehiculoExistente.setPlaca(vehiculoActualizado.getPlaca());
                    return ResponseEntity.ok(service.guardar(vehiculoExistente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Optional<Vehiculo> vehiculo = service.buscarPorNumeroId(id);
        if (vehiculo.isPresent()) {
            service.eliminarPorNumeroId(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}