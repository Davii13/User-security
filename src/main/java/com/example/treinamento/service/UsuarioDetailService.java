package com.example.treinamento.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.User;

import com.example.treinamento.model.Usuario;
import com.example.treinamento.repository.UsuarioRepository;
@Service
public class UsuarioDetailService implements UserDetailsService {
    private final UsuarioRepository usuarioRepository;
    
    public UsuarioDetailService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    Usuario usuario= usuarioRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("usuario nao encontrado") ) ;
    
    return User.builder()
    .username(usuario.getUsername())
    .password(usuario.getPassword())
    .roles("USER")
    .build();
    
    }

}
