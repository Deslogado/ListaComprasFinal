package com.example.demo.servico;

import com.example.demo.entidade.ListaItemEntity;
import com.example.demo.entidade.ListaItemId;
import com.example.demo.repositorio.ListaItemRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ListaItemService {

    private final ListaItemRepository listaItemRepository;

    public ListaItemService(ListaItemRepository listaItemRepository) {
        this.listaItemRepository = listaItemRepository;
    }

    public ListaItemEntity cadastrar(ListaItemEntity listaItem) {
        return listaItemRepository.save(listaItem);
    }

    public List<ListaItemEntity> listarPorLista(Integer listaId) {
        return listaItemRepository.findByLista_Id(listaId);
    }

    public void excluir(ListaItemId id) {
        listaItemRepository.deleteById(id);
    }
}