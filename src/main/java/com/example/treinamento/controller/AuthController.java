package com.example.treinamento.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.treinamento.service.UsuarioService;
import java.util.*;
import java.util.Optional;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.treinamento.model.Usuario;
import com.example.treinamento.security.JwtUtil;


@RestController
@RequestMapping("/auth")
public class AuthController {
    
    private final UsuarioService UsuarioService;

    public AuthController(UsuarioService usuarioService) {
        UsuarioService = usuarioService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> request) {
        Usuario usuario= UsuarioService.RegistrarUsuario(request.get("username"),"password");
        
        return ResponseEntity.ok(usuario);
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String,String> request) {
        Optional<Usuario> usuario = UsuarioService.buscarPorUsername(request.get("username"));
        if(usuario.isPresent()&& usuario.get().getPassword().equals(request.get("password"))){
        String token=JwtUtil.generateToken(usuario.get().getUsername());
        return ResponseEntity.ok(Map.of("token", token));
        }

        return ResponseEntity.status(401).body("Crendenciais invalidas");
    }
    

}
