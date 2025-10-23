package com.sistemainventario.backend.controllers;


import com.sistemainventario.backend.entities.Producto;
import com.sistemainventario.backend.services.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController

public class ProductController {

    final private ProductService service;


    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Producto>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> details(@PathVariable Long id) {
        Optional<Producto> product = service.findById(id);
        if (product.isPresent()) {
            return ResponseEntity.ok(optionalProduct.orElseThrow());
        }
        else{

        }
    }
}
