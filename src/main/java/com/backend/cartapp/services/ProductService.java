package com.backend.cartapp.services;

import java.util.List;
import com.backend.cartapp.models.entities.Product;

// Defino la interfaz ProductService.
// Aquí establezco los métodos que cualquier servicio de productos debe implementar.
// Es como un "contrato" que asegura que siempre habrá estas funciones disponibles.
public interface ProductService {

    // Método para obtener todos los productos de la base de datos.
    List<Product> findAll();

    // Método para obtener solo los productos destacados (isFeatured = true).
    List<Product> findFeatured();

    // Método para guardar un producto nuevo o actualizar uno existente.
    Product save(Product product);

    // Método para buscar un producto por su ID.
    // Si el producto existe, lo devuelve; si no, puede devolver null.
    Product findById(Long id);

    // Método para eliminar un producto por su ID.
    // No devuelve nada, solo borra el registro de la base de datos.
    void delete(Long id);
}