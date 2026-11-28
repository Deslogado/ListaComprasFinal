package com.example.demo.controller;

import com.example.demo.entidade.ItemEntity;
import com.example.demo.entidade.ListaEntity;
import com.example.demo.entidade.ListaItemEntity;
import com.example.demo.entidade.ListaItemId;
import com.example.demo.servico.ItemService;
import com.example.demo.servico.ListaService;
import com.example.demo.servico.ListaItemService;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/listas/{listaId}/itens")
public class ItemController {

    private final ItemService itemService;
    private final ListaService listaService;
    private final ListaItemService listaItemService;

    public ItemController(
            ItemService itemService,
            ListaService listaService,
            ListaItemService listaItemService) {

        this.itemService = itemService;
        this.listaService = listaService;
        this.listaItemService = listaItemService;
    }

    private Optional<ListaEntity> buscarListaDoUsuario(
            Integer listaId, HttpSession session) {

        Integer usuarioId = (Integer) session.getAttribute("usuarioLogado");

        if (usuarioId == null) {
            return Optional.empty();
        }

        return listaService.listarPorUsuario(usuarioId)
                .stream()
                .filter(lista -> lista.getId().equals(listaId))
                .findFirst();
    }

    @PostMapping("/cadastrar")
    public String cadastrar(
            @PathVariable Integer listaId,
            @RequestParam String nome,
            @RequestParam(required = false) String marcaFornecedor,
            @RequestParam Integer quantidade,
            HttpSession session) {

        Optional<ListaEntity> resultado =
                buscarListaDoUsuario(listaId, session);

        if (resultado.isEmpty()) {
            return "redirect:/listas";
        }

        ItemEntity item = new ItemEntity();
        item.setNome(nome);
        item.setMarcaFornecedor(marcaFornecedor);
        item.setQuantidade(quantidade);
        item.setComprado(false);

        item = itemService.cadastrar(item);

        ListaItemEntity listaItem = new ListaItemEntity();
        listaItem.setId(new ListaItemId(listaId, item.getId()));
        listaItem.setLista(resultado.get());
        listaItem.setItem(item);
        listaItem.setQuantidade(quantidade);
        listaItem.setComprado(false);

        listaItemService.cadastrar(listaItem);

        return "redirect:/listas/" + listaId + "/itens";
    }

    @PostMapping("/{itemId}/comprado")
    public String marcarComprado(
            @PathVariable Integer listaId,
            @PathVariable Integer itemId,
            HttpSession session) {

        if (buscarListaDoUsuario(listaId, session).isEmpty()) {
            return "redirect:/listas";
        }

        listaItemService.listarPorLista(listaId).stream()
                .filter(registro -> registro.getItem().getId().equals(itemId))
                .findFirst()
                .ifPresent(registro -> {
                    registro.setComprado(!registro.getComprado());
                    listaItemService.cadastrar(registro);
                });

        return "redirect:/listas/" + listaId + "/itens";
    }

    @PostMapping("/{itemId}/excluir")
    public String excluir(
            @PathVariable Integer listaId,
            @PathVariable Integer itemId,
            HttpSession session) {

        if (buscarListaDoUsuario(listaId, session).isEmpty()) {
            return "redirect:/listas";
        }

        Optional<ListaItemEntity> resultado = listaItemService
                .listarPorLista(listaId)
                .stream()
                .filter(registro -> registro.getItem().getId().equals(itemId))
                .findFirst();

        if (resultado.isPresent()) {
            listaItemService.excluir(resultado.get().getId());
            itemService.excluir(itemId);
        }

        return "redirect:/listas/" + listaId + "/itens";
    }

    @GetMapping("/{itemId}/editar")
    public String exibirEdicao(
            @PathVariable Integer listaId,
            @PathVariable Integer itemId,
            Model model,
            HttpSession session) {

        if (buscarListaDoUsuario(listaId, session).isEmpty()) {
            return "redirect:/listas";
        }

        Optional<ListaItemEntity> resultado = listaItemService
                .listarPorLista(listaId)
                .stream()
                .filter(registro -> registro.getItem().getId().equals(itemId))
                .findFirst();

        if (resultado.isEmpty()) {
            return "redirect:/listas/" + listaId + "/itens";
        }

        model.addAttribute("listaId", listaId);
        model.addAttribute("registro", resultado.get());

        return "editar-item";
    }

    @PostMapping("/{itemId}/editar")
    public String editar(
            @PathVariable Integer listaId,
            @PathVariable Integer itemId,
            @RequestParam String nome,
            @RequestParam(required = false) String marcaFornecedor,
            @RequestParam Integer quantidade,
            HttpSession session) {

        if (buscarListaDoUsuario(listaId, session).isEmpty()) {
            return "redirect:/listas";
        }

        Optional<ListaItemEntity> resultado = listaItemService
                .listarPorLista(listaId)
                .stream()
                .filter(registro -> registro.getItem().getId().equals(itemId))
                .findFirst();

        if (resultado.isEmpty()) {
            return "redirect:/listas/" + listaId + "/itens";
        }

        ListaItemEntity registro = resultado.get();

        ItemEntity item = registro.getItem();
        item.setNome(nome);
        item.setMarcaFornecedor(marcaFornecedor);
        item.setQuantidade(quantidade);

        itemService.cadastrar(item);

        registro.setQuantidade(quantidade);
        listaItemService.cadastrar(registro);

        return "redirect:/listas/" + listaId + "/itens";
    }
}