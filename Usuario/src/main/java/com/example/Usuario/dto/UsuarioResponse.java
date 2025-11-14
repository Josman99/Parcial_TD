package com.example.Usuario.dto;

public class UsuarioResponse {
    
    private final String nombre;

    public UsuarioResponse( String nombre) {

        this.nombre = nombre;
    }
 
    public String getNombre() {
        return nombre;
    }

}
