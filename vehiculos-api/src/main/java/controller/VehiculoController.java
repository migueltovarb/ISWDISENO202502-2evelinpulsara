package controller;

import model.Vehiculo;
import service.VehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
@CrossOrigin(origins = "*")
public class VehiculoController {

    @Autowired
    private VehiculoService service;

    // GET /api/vehiculos
    @GetMapping
    public List<Vehiculo> listar() {
        return service.listarTodos();
    }

    // GET /api/vehiculos/1
    @GetMapping("/{id}")
    public ResponseEntity<Vehiculo> obtener(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/vehiculos
    @PostMapping
    public Vehiculo crear(@RequestBody Vehiculo vehiculo) {
        return service.guardar(vehiculo);
    }

    // PUT /api/vehiculos/1  ← ¡IMPORTANTE: debe tener {id} en la URL!
    @PutMapping("/{id}")
    public ResponseEntity<Vehiculo> actualizar(@PathVariable Long id, @RequestBody Vehiculo vehiculoActualizado) {
        return service.buscarPorId(id)
                .map(vehiculoExistente -> {
                    vehiculoExistente.setMarca(vehiculoActualizado.getMarca());
                    vehiculoExistente.setModelo(vehiculoActualizado.getModelo());
                    vehiculoExistente.setAnio(vehiculoActualizado.getAnio());  // ← getAnio() en lugar de getAño()
                    vehiculoExistente.setPlaca(vehiculoActualizado.getPlaca());
                    return ResponseEntity.ok(service.guardar(vehiculoExistente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/vehiculos/1  ← ¡IMPORTANTE: debe tener {id} en la URL!
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (service.buscarPorId(id).isPresent()) {
            service.eliminar(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}