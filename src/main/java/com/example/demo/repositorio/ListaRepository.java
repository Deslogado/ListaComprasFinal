package com.example.demo.repositorio;

import com.example.demo.entidade.ListaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ListaRepository extends JpaRepository<ListaEntity, Integer> {

    List<ListaEntity> findByUsuario_Id(Integer usuarioId);

}