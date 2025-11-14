package com.example.Operacion.dto;

import lombok.Data;

@Data
public class OperacionCreateRequest {

    private Integer idCliente;
    private String tipoOperacion;
    private double total;
    
}
