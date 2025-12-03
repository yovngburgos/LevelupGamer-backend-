package com.backend.cartapp.models.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// @Entity indica que esta clase es una entidad JPA.
// Esto significa que se va a mapear a una tabla en la base de datos.
@Entity
// @Table me permite definir el nombre de la tabla en la base de datos.
// En este caso, la tabla se llama "products".
@Table(name="products")
public class Product {

    // @Id indica que este campo es la clave primaria.
    // @GeneratedValue con strategy=IDENTITY hace que el ID se genere automáticamente en la BD.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Campos básicos del producto
    private String name;        // Nombre del producto
    private String description; // Descripción del producto
    private Long price;         // Precio del producto
    private String imageUrl;    // URL de la imagen del producto
    private Boolean isFeatured = false; // Indica si el producto es destacado (por defecto false)

    // Métodos getter y setter para cada campo.
    // Los getters sirven para obtener el valor, los setters para modificarlo.

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public Long getPrice() {
        return price;
    }
    public void setPrice(Long price) {
        this.price = price;
    }

    public String getImageUrl() {
        return imageUrl;
    }
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Boolean getIsFeatured() {
        return isFeatured;
    }
    public void setIsFeatured(Boolean isFeatured) {
        this.isFeatured = isFeatured;
    }
}