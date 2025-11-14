package com.example.Producto.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.Producto.model.ProductoModel;



@Repository
public interface IProductoRepository extends CrudRepository<ProductoModel,Long> {

    
    
}
