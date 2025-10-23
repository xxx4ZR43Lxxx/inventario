package com.sistemainventario.backend.controllers;


import com.sistemainventario.backend.entities.Producto;
import com.sistemainventario.backend.services.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController

public class ProductController {

    final private ProductService service;


    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Producto>> list() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> details(@PathVariable Long id) {
        Optional<Producto> optionalProducto = service.findById(id);
        if (optionalProducto.isPresent()) {
            return ResponseEntity.ok(optionalProducto.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Producto> create(@RequestBody Producto producto) {

        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(producto));

    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> update(@PathVariable Long id, @RequestBody Producto producto) {
        Optional<Producto> optionalProducto = service.findById(id);
        if (optionalProducto.isPresent()) {
            Producto productDB = optionalProducto.orElseThrow();
            productDB.setDescripcion(producto.getDescripcion());
            productDB.setNombre(producto.getNombre());
            productDB.setPrecio(producto.getPrecio());
            return ResponseEntity.status(HttpStatus.CREATED).body(service.save(productDB));
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Producto> delete(@PathVariable Long id) {
        Optional<Producto> optionalProducto = service.findById(id);
        if (optionalProducto.isPresent()) {
            Producto productDelete = service.deleteById(id).orElseThrow();
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(productDelete);

        }
        return ResponseEntity.notFound().build();
    }
}
