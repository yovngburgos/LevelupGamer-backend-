package com.backend.cartapp.models.dto;

// Defino la clase ProductRequest.
// Esta clase es un DTO (Data Transfer Object).
// Sirve para recibir datos desde el frontend cuando se crea o actualiza un producto.
public class ProductRequest {
    // Campos que representan la información básica de un producto.
    private String name;        // Nombre del producto
    private String description; // Descripción del producto
    private Long price;         // Precio del producto
    private String imageUrl;    // URL de la imagen del producto
    private Boolean isFeatured; // Indica si el producto es destacado o no

    // Métodos getter y setter para cada campo.
    // Los getters permiten leer el valor, los setters permiten modificarlo.

    public String getName(){ return name; }
    public void setName(String n){ this.name = n; }

    public String getDescription(){ return description; }
    public void setDescription(String d){ this.description = d; }

    public Long getPrice(){ return price; }
    public void setPrice(Long p){ this.price = p; }

    public String getImageUrl(){ return imageUrl; }
    public void setImageUrl(String url){ this.imageUrl = url; }

    public Boolean getIsFeatured(){ return isFeatured; }
    public void setIsFeatured(Boolean f){ this.isFeatured = f; }
}