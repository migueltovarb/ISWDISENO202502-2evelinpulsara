package com.evelin.vehiculos_api.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "vehiculos")
public class Vehiculo {

    @Id
    private String id; // MongoDB lo maneja internamente

    @Field("numero_id")
    private Long numeroId;

    private String marca;
    private String modelo;
    private int anio;
    private String placa;

    // Constructor vacío (obligatorio)
    public Vehiculo() {}

    // Getters y Setters (¡no falten!)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Long getNumeroId() { return numeroId; }
    public void setNumeroId(Long numeroId) { this.numeroId = numeroId; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "id='" + id + '\'' +
                ", numeroId=" + numeroId +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", anio=" + anio +
                ", placa='" + placa + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vehiculo vehiculo = (Vehiculo) o;
        return id != null && id.equals(vehiculo.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}