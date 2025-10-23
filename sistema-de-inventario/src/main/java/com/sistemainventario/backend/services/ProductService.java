package com.sistemainventario.backend.services;

import com.sistemainventario.backend.entities.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<Producto> findAll();
    Optional<Producto> findById(Long id);
    Producto save(Producto product);
    Optional<Producto> deleteById(Long id);
    Optional<Producto> findByName(Long id);
}
