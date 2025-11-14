package com.example.Producto.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Producto.constans.RoutesConstant;
import com.example.Producto.dto.ProductoRequest;
import com.example.Producto.dto.ProductoResponse;
import com.example.Producto.mapper.ProductoMapper;
import com.example.Producto.model.ProductoModel;
import com.example.Producto.service.ProductoService;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping(RoutesConstant.API_BASE)
@RequiredArgsConstructor
public class ProductoController {

    
    private final ProductoService customService;


    private final ProductoMapper customMapper;


    @PutMapping(RoutesConstant.PRODUCTO_UPDATE)
    public ResponseEntity<ProductoResponse>update(@PathVariable Long id,@RequestBody ProductoRequest custom){
        ProductoModel update=customService.update(id, custom);
        return (update != null)
             ?ResponseEntity.ok(customMapper.toResponse(update))
             :ResponseEntity.notFound().build();
    }

     
   



    
}
