package com.evelin.vehiculos_api.repository;

import com.evelin.vehiculos_api.model.Vehiculo;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VehiculoRepository extends MongoRepository<Vehiculo, String> {
    Optional<Vehiculo> findByNumeroId(Long numeroId);
}