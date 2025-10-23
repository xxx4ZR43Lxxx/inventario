package com.sistemainventario.backend.respositories;

import org.springframework.data.repository.CrudRepository;
import com.sistemainventario.backend.entities.Producto;

public interface ProductRespository extends CrudRepository <Producto, Long> {
}
