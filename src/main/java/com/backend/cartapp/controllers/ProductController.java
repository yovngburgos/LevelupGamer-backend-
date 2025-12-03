package com.backend.cartapp.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;

import com.backend.cartapp.services.ProductService;
import com.backend.cartapp.models.entities.Product;
import com.backend.cartapp.models.dto.ProductRequest;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    @Autowired
    private ProductService service;

    // GET /products → devuelve todos los productos
    @GetMapping("/products")
    public List<Product> list() {
        return service.findAll();
    }

    // GET /featuredproducts → devuelve solo los destacados
    @GetMapping("/featuredproducts")
    public List<Product> getFeaturedProducts() {
        return service.findFeatured();
    }

    // Endpoint GET /products/{id}
    // Sirve para obtener un producto específico por su ID.
    @GetMapping("/products/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            Product p = service.findById(id);
            if (p == null) {
                // Si no existe, devuelvo 404 Not Found
                return ResponseEntity.notFound().build();
            }
            // Si existe, devuelvo el producto con 200 OK
            return ResponseEntity.ok(p);
        } catch (Exception e) {
            // Si algo falla, devuelvo 400 Bad Request con el mensaje
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // POST /products → crea un producto nuevo
    @PostMapping("/products")
    public ResponseEntity<?> create(@RequestBody ProductRequest request){
        try{
            Product p = new Product();
            p.setName(request.getName());
            p.setDescription(request.getDescription());
            p.setPrice(request.getPrice());
            p.setImageUrl(request.getImageUrl());
            p.setIsFeatured(request.getIsFeatured());

            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(p));
        }catch(Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // PUT /products/{id} → actualiza un producto existente
    @PutMapping("/products/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ProductRequest request){
        try{
            Product p = service.findById(id);
            if(p == null){
                return ResponseEntity.notFound().build();
            }
            p.setName(request.getName());
            p.setDescription(request.getDescription());
            p.setPrice(request.getPrice());
            p.setImageUrl(request.getImageUrl());
            p.setIsFeatured(request.getIsFeatured());

            return ResponseEntity.ok(service.save(p));
        }catch(Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // DELETE /products/{id} → elimina un producto por ID
    @DeleteMapping("/products/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        try{
            Product p = service.findById(id);
            if(p == null){
                return ResponseEntity.notFound().build();
            }
            service.delete(id);
            return ResponseEntity.noContent().build(); // 204 sin contenido
        }catch(Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}