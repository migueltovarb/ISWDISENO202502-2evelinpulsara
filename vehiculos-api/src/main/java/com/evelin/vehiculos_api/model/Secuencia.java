package com.evelin.vehiculos_api.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "secuencias")
public class Secuencia {
    @Id
    private String id;
    private Long valor;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Long getValor() { return valor; }
    public void setValor(Long valor) { this.valor = valor; }
}