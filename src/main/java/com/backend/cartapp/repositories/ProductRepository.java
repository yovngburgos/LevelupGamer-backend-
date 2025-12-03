package com.backend.cartapp.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import com.backend.cartapp.models.entities.Product;

// Defino la interfaz ProductRepository.
// Extiende de CrudRepository, lo que me da métodos básicos para trabajar con la BD
// (guardar, buscar por id, listar todos, eliminar, etc.).
public interface ProductRepository extends CrudRepository<Product, Long> {

    // Método personalizado: busca todos los productos que tengan isFeatured = true.
    // Spring Data JPA entiende el nombre del método y genera la consulta automáticamente.
    List<Product> findByIsFeaturedTrue();
}