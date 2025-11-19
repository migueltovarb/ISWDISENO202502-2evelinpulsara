package model;

import jakarta.persistence.*;

@Entity
@Table(name = "vehiculos")
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String marca;
    private String modelo;
    private int anio;      // ← Cambiado de "año" a "anio"
    private String placa;

    // Constructor vacío (obligatorio para JPA)
    public Vehiculo() {}

    // Constructor con todos los campos
    public Vehiculo(Long id, String marca, String modelo, int anio, String placa) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.placa = placa;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {      // ← Cambiado de "getAño" a "getAnio"
        return anio;
    }

    public void setAnio(int anio) {      // ← Cambiado de "setAño" a "setAnio"
        this.anio = anio;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    // toString()
    @Override
    public String toString() {
        return "Vehiculo{" +
                "id=" + id +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", anio=" + anio +      // ← Cambiado
                ", placa='" + placa + '\'' +
                '}';
    }

    // equals()
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehiculo vehiculo)) return false;
        return id != null && id.equals(vehiculo.id);
    }

    // hashCode()
    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}