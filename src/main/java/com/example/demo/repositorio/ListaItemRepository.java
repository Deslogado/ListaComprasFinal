package com.example.demo.repositorio;

import com.example.demo.entidade.ListaItemEntity;
import com.example.demo.entidade.ListaItemId;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ListaItemRepository extends JpaRepository<ListaItemEntity, ListaItemId> {

    List<ListaItemEntity> findByLista_Id(Integer listaId);
}