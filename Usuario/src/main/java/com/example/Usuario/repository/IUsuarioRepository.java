package com.example.Usuario.repository;

import org.springframework.data.repository.CrudRepository;

import com.example.Usuario.model.UsuarioModel;

public interface IUsuarioRepository extends CrudRepository<UsuarioModel, String> {
    
}
