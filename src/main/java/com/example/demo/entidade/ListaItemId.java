package com.example.demo.entidade;

import java.io.Serializable;
import java.util.Objects;
import jakarta.persistence.Embeddable;

@Embeddable
public class ListaItemId implements Serializable {

    private Integer listaId;
    private Integer itemId;

    public ListaItemId() {
    }

    public ListaItemId(Integer listaId, Integer itemId) {
        this.listaId = listaId;
        this.itemId = itemId;
    }

    public Integer getListaId() {
        return listaId;
    }

    public void setListaId(Integer listaId) {
        this.listaId = listaId;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) return true;
        if (!(objeto instanceof ListaItemId)) return false;

        ListaItemId outro = (ListaItemId) objeto;

        return Objects.equals(listaId, outro.listaId)
                && Objects.equals(itemId, outro.itemId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(listaId, itemId);
    }
}