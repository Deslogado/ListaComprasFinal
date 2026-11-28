package com.example.demo.entidade;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ItemEntityTest {

    @Test
    public void deveCriarItemComQuantidadeValida() {
        ItemEntity item = new ItemEntity("Arroz", 2, "Tio João");

        assertEquals("Arroz", item.getNome());
        assertEquals(2, item.getQuantidade());
        assertEquals("Tio João", item.getMarcaFornecedor());
        assertFalse(item.getComprado());
    }

    @Test
    public void deveMarcarItemComoComprado() {
        ItemEntity item = new ItemEntity("Feijão", 1, "Camil");

        item.marcarComoComprado();

        assertTrue(item.getComprado());
    }

    @Test
    public void devePermitirAlterarQuantidadeParaValorPositivo() {
        ItemEntity item = new ItemEntity("Leite", 1, "Italac");

        item.alterarQuantidade(5);

        assertEquals(5, item.getQuantidade());
    }

    @Test
    public void naoDeveCriarItemComQuantidadeZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ItemEntity("Açúcar", 0, "União");
        });
    }

    @Test
    public void naoDeveAlterarQuantidadeParaValorNegativo() {
        ItemEntity item = new ItemEntity("Café", 2, "Melitta");

        assertThrows(IllegalArgumentException.class, () -> {
            item.alterarQuantidade(-1);
        });
    }
}