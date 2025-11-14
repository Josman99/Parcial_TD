package com.example.Operacion.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Operacion.constans.RoutesConstant;
import com.example.Operacion.dto.OperacionCreateRequest;
import com.example.Operacion.dto.OperacionResponse;
import com.example.Operacion.mapper.OperacionMapper;
import com.example.Operacion.model.OperacionModel;
import com.example.Operacion.service.OperacionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(RoutesConstant.API_BASE)
@RequiredArgsConstructor
public class OperacionController {


    
    private final OperacionService operacionService;


    private final OperacionMapper operacionMapper;



    @PostMapping(RoutesConstant.OPERACION_REGISTER)
    public ResponseEntity<OperacionResponse> create(@RequestBody OperacionCreateRequest op){
        OperacionModel create= operacionService.create(op);
        return ResponseEntity.ok(operacionMapper.toResponse(create));
    }




    
}
