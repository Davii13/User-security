package com.example.treinamento.service;
import com.example.treinamento.repository.UsuarioRepository;
import com.example.treinamento.model.Usuario;

import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }
    public Usuario RegistrarUsuario(String username, String password) {
        String senhaCriptografada=passwordEncoder.encode(password);
      Usuario user= new Usuario(username,senhaCriptografada);
      return usuarioRepository.save(user);
    }
    public Optional<Usuario> buscarPorUsername(String username){
        return usuarioRepository.findByUsername(username);
    }
    
}
