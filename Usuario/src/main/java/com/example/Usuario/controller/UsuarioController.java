package com.example.Usuario.controller;

// import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Usuario.constans.RoutesConstant;
import com.example.Usuario.dto.UsuarioRequest;
import com.example.Usuario.dto.UsuarioResponse;
// import com.example.Usuario.model.UsuarioModel;
import com.example.Usuario.service.UsuarioService;

@RestController
@RequestMapping(RoutesConstant.API_BASE)
public class UsuarioController {
    @Autowired
    UsuarioService usuarioService;

    Logger logger = LoggerFactory.getLogger(UsuarioController.class);

    // @GetMapping("/get-all")
    // public List<UsuarioModel> get(){
    //     return usuarioService.getAll();
    // }

    @PostMapping(RoutesConstant.LOGIN)
    public ResponseEntity<?> post(@RequestBody UsuarioRequest request) throws Exception {
        logger.info("Post: nombre {} - clave {}", request.getNombre(), request.getClave());

          if (!usuarioService.validatedCredentials(request.getNombre(), request.getClave())) {
            return new ResponseEntity<String>("INVALID_CREDENTIALS", HttpStatus.UNAUTHORIZED);
        }
    
        UsuarioResponse response = new UsuarioResponse(request.getNombre());

        return ResponseEntity.ok(response);
    }
}
