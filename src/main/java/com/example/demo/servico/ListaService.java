package com.example.demo.servico;

import com.example.demo.entidade.ListaEntity;
import com.example.demo.repositorio.ListaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ListaService {

    private final ListaRepository listaRepository;

    public ListaService(ListaRepository listaRepository) {
        this.listaRepository = listaRepository;
    }

    public ListaEntity cadastrar(ListaEntity lista) {
        return listaRepository.save(lista);
    }

    public List<ListaEntity> listarTodas() {
        return listaRepository.findAll();
    }

    public List<ListaEntity> listarPorUsuario(Integer usuarioId) {
        return listaRepository.findByUsuario_Id(usuarioId);
    }

    public Optional<ListaEntity> buscarPorId(Integer id) {
        return listaRepository.findById(id);
    }

    public void excluir(Integer id) {
        listaRepository.deleteById(id);
    }
}