package com.example.Producto.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.example.Producto.dto.ProductoRequest;
import com.example.Producto.dto.ProductoResponse;
import com.example.Producto.model.ProductoModel;



@Component
public class ProductoMapper {

    private ModelMapper mapper = new ModelMapper();

    public void updateRequest(ProductoRequest request, ProductoModel entity) {
        mapper.map(request, entity);
    }


    public ProductoResponse toResponse(ProductoModel entity){
        return mapper.map(entity, ProductoResponse.class);
    }
    
   
}
