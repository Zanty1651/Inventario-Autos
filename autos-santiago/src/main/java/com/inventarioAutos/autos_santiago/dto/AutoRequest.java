package com.inventarioAutos.autos_santiago.dto;


public class AutoRequest {

    private String marca;
    private String modelo;
    private Double precio;

    public AutoRequest() {
    }

    
    public AutoRequest(String marca, String modelo, Double precio) {
        this.marca  = marca;
        this.modelo = modelo;
        this.precio = precio;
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


   
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }
}