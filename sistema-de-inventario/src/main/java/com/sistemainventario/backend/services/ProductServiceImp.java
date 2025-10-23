package com.sistemainventario.backend.services;

import com.sistemainventario.backend.entities.Producto;
import org.springframework.stereotype.Service;

import com.sistemainventario.backend.respositories.ProductRespository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service

public class ProductServiceImp implements ProductService {
    final private ProductRespository repository;

    public ProductServiceImp(ProductRespository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)


    @Override
    public List<Producto> findAll() {
        return (List<Producto>) repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Producto> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    @Transactional
    public Producto save(Producto product) {
        return repository.save(product);
    }

    @Override
    @Transactional
    public Optional<Producto> deleteById(Long id) {
        Optional<Producto> productOptional = repository.findById(id);
        if (productOptional.isPresent()) {
            repository.deleteById(id);
            return productOptional;
        }
        return Optional.empty();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Producto> findByName(Long id) {
        return repository.findById(id);
    }
}
