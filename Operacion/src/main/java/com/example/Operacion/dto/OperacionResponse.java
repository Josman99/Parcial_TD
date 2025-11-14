package com.example.Operacion.dto;

import lombok.Data;

@Data
public class OperacionResponse {

    private Integer idOperacion;
    private Integer idCliente;
    private String tipoOperacion;
    private double total;
    
    
}
