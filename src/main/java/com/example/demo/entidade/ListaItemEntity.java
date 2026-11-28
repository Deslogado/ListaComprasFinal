package com.example.demo.entidade;

import jakarta.persistence.*;

@Entity
@Table(name = "lista_item")
public class ListaItemEntity {

    @EmbeddedId
    private ListaItemId id;

    @ManyToOne
    @MapsId("listaId")
    @JoinColumn(name = "lista_id")
    private ListaEntity lista;

    @ManyToOne
    @MapsId("itemId")
    @JoinColumn(name = "item_id")
    private ItemEntity item;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(nullable = false)
    private Boolean comprado;

    public ListaItemEntity() {
    }

    public ListaItemId getId() {
        return id;
    }

    public void setId(ListaItemId id) {
        this.id = id;
    }

    public ListaEntity getLista() {
        return lista;
    }

    public void setLista(ListaEntity lista) {
        this.lista = lista;
    }

    public ItemEntity getItem() {
        return item;
    }

    public void setItem(ItemEntity item) {
        this.item = item;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Boolean getComprado() {
        return comprado;
    }

    public void setComprado(Boolean comprado) {
        this.comprado = comprado;
    }
}