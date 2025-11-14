package com.example.Operacion.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.example.Operacion.dto.OperacionCreateRequest;
import com.example.Operacion.dto.OperacionResponse;
import com.example.Operacion.model.OperacionModel;




@Component
public class OperacionMapper {

    private ModelMapper mapper = new ModelMapper();

  


    public OperacionResponse toResponse(OperacionModel entity){
        return mapper.map(entity, OperacionResponse.class);
    }
    
    public OperacionModel createRequest(OperacionCreateRequest request){

        return mapper.map(request,OperacionModel.class );
    }
}
