package com.evelin.vehiculos_api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import com.evelin.vehiculos_api.model.Secuencia;

@Service
public class SecuenciaService {

    @Autowired
    private MongoTemplate mongoTemplate;

    public long generarSiguienteId(String nombreSecuencia) {
        Query query = new Query(Criteria.where("_id").is(nombreSecuencia));
        Update update = new Update().inc("valor", 1);
        Secuencia secuencia = mongoTemplate.findAndModify(
            query,
            update,
            Secuencia.class
        );
        if (secuencia == null) {
            Secuencia nueva = new Secuencia();
            nueva.setId(nombreSecuencia);
            nueva.setValor(1L);
            mongoTemplate.save(nueva);
            return 1;
        }
        return secuencia.getValor() + 1;
    }
}