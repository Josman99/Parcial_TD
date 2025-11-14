package com.example.Usuario.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "usuario")
public class UsuarioModel {
    @Id
    private String idUsuario;
    private String nombre;
    private String clave;
    
}
