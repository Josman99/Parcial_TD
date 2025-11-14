package com.example.Usuario.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Usuario.model.UsuarioModel;
import com.example.Usuario.repository.IUsuarioRepository;

@Service
public class UsuarioService {
    
    @Autowired
    IUsuarioRepository usuarioRepository;

    public List<UsuarioModel> getAll() {
        return (List<UsuarioModel>) usuarioRepository.findAll();
    }

    public Boolean validatedCredentials(String nombre, String clave) {
        List<UsuarioModel> result = (List<UsuarioModel>) usuarioRepository.findAll();
        List<UsuarioModel> resultFilter = result.stream()
                .filter(t -> t.getNombre().equals(nombre) && t.getClave().equals(clave))
                .collect(Collectors.toList());
        if (null == resultFilter || resultFilter.isEmpty()) {
            return false;
        }
        return true;
    }
}
