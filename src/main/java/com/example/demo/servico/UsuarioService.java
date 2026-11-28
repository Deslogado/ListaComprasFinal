package com.example.demo.servico;

import com.example.demo.entidade.UsuarioEntity;
import com.example.demo.repositorio.UsuarioRepository;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioEntity cadastrar(UsuarioEntity usuario) {
        return usuarioRepository.save(usuario);
    }

    public Optional<UsuarioEntity> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    public Optional<UsuarioEntity> buscarPorId(Integer id) {
        return usuarioRepository.findById(id);
    }
}