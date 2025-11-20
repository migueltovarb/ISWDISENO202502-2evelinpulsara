package com.evelin.vehiculos_api.service;

import com.evelin.vehiculos_api.model.Vehiculo;
import com.evelin.vehiculos_api.repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehiculoService {

    @Autowired
    private VehiculoRepository repo;

    public Vehiculo guardar(Vehiculo vehiculo) {
        
        long maxId = repo.findAll().stream()
            .filter(v -> v.getNumeroId() != null)
            .mapToLong(Vehiculo::getNumeroId)
            .max()
            .orElse(0L);
        
        vehiculo.setNumeroId(maxId + 1);
        return repo.save(vehiculo);
    }

    public List<Vehiculo> listarTodos() {
        return repo.findAll();
    }

    public Optional<Vehiculo> buscarPorNumeroId(Long numeroId) {
        return repo.findByNumeroId(numeroId);
    }

    public void eliminarPorNumeroId(Long numeroId) {
        repo.findByNumeroId(numeroId)
            .ifPresent(vehiculo -> repo.deleteById(vehiculo.getId()));
    }
}