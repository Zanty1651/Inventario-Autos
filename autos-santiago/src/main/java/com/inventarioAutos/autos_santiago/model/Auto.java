package com.inventarioAutos.autos_santiago.model;


public class Auto {

  
    private Long   id;
    private String marca;
    private String modelo;
    private Double precio;

    public Auto() {
    }

    public Auto(Long id, String marca, String modelo, Double precio) {
        this.id     = id;
        this.marca  = marca;
        this.modelo = modelo;
        this.precio = precio;
    }


    public Auto(String marca, String modelo, Double precio) {
        this.marca  = marca;
        this.modelo = modelo;
        this.precio = precio;
    }


    public Long getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public Double getPrecio() {
        return precio;
    }

  
    public void setId(Long id) {
        this.id = id;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Auto{" +
                "id="     + id     +
                ", marca='"  + marca  + '\'' +
                ", modelo='" + modelo + '\'' +
                ", precio="  + precio +
                '}';
    }
}