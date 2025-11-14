package com.example.Operacion.service;


import org.springframework.stereotype.Service;

import com.example.Operacion.dto.OperacionCreateRequest;
import com.example.Operacion.mapper.OperacionMapper;
import com.example.Operacion.model.OperacionModel;
import com.example.Operacion.repository.IOperacionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OperacionService {


    private final IOperacionRepository producRepository;

    
    private final OperacionMapper productMapper;

  

    public OperacionModel create(OperacionCreateRequest op){  
          
        OperacionModel entity = productMapper.createRequest(op);
        return producRepository.save(entity);
    }

    
    
}
