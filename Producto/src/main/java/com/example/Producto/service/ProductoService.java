package com.example.Producto.service;

import org.springframework.stereotype.Service;

import com.example.Producto.dto.ProductoRequest;
import com.example.Producto.exception.ResourceNotFoundException;
import com.example.Producto.mapper.ProductoMapper;
import com.example.Producto.model.ProductoModel;
import com.example.Producto.repository.IProductoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoService {


    private final IProductoRepository producRepository;

    
    private final ProductoMapper productMapper;

   

    public ProductoModel update(Long id,ProductoRequest custom){
        ProductoModel existing = producRepository.findById(id).orElse(null);
        if(existing == null){

           throw new ResourceNotFoundException("Producto con ID " + id + " no encontrado"); 
        }
            productMapper.updateRequest(custom, existing);
            return producRepository.save(existing);
          
        
    }

    
}
