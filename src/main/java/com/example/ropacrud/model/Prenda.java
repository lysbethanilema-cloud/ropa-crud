package com.example.ropacrud.model;

import jakarta.persistence.*;

@Entity
@Table(name = "prendas")
public class Prenda {

    @Id
    @GeneratedValue(strategy = GenerationType. IDENTITY)
    private Long id;

    private String talla;
    private String marca;
    private String material;

    public Prenda() {
}

public Prenda(String talla, String marca, String material) {
    this.talla = talla;
    this.marca = marca;
    this.material = material;
}

    public Long getId() {
        return id;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public String toString() {
        return "Prenda{" +
                "id=" + id +
                ", talla='" + talla + '\'' +
                ", marca='" + marca + '\'' +
                ", material='" + material + '\'' +
                '}';
    }
}