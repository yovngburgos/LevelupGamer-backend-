package com.backend.cartapp.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.backend.cartapp.repositories.ProductRepository;
import com.backend.cartapp.models.entities.Product;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository repository;

    @Override
    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return (List<Product>) repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> findFeatured() {
        return repository.findByIsFeaturedTrue();
    }

    @Override
    @Transactional
    public Product save(Product product){
        return repository.save(product);
    }

    // Método para buscar un producto por ID
    @Override
    @Transactional(readOnly = true)
    public Product findById(Long id) {
        // Uso Optional para evitar errores si no existe el producto
        return repository.findById(id).orElse(null);
    }

    // Método para eliminar un producto por ID
    @Override
    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}