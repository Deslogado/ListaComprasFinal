package com.example.demo.servico;

import com.example.demo.entidade.ItemEntity;
import com.example.demo.repositorio.ItemRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ItemService {

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    public ItemEntity cadastrar(ItemEntity item) {
        return itemRepository.save(item);
    }

    public List<ItemEntity> listarTodos() {
        return itemRepository.findAll();
    }

    public void excluir(Integer id) {
        itemRepository.deleteById(id);
    }
}