package com.inventarioAutos.autos_santiago.dto;


public class AutoResponse {

    private Long   id;
    private String marca;
    private String modelo;
    private Double precio;
    private String precioFormateado; 

  
    public AutoResponse() {
    }

    public AutoResponse(Long id, String marca, String modelo, Double precio) {
        this.id               = id;
        this.marca            = marca;
        this.modelo           = modelo;
        this.precio           = precio;
        this.precioFormateado = String.format("$ %,.2f USD", precio);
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

    public String getPrecioFormateado() {
        return precioFormateado;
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
        this.precio           = precio;
        this.precioFormateado = String.format("$ %,.2f USD", precio);
    }

    public void setPrecioFormateado(String precioFormateado) {
        this.precioFormateado = precioFormateado;
    }
}