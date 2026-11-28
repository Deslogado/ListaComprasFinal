package com.example.demo.controller;

import com.example.demo.entidade.ListaEntity;
import com.example.demo.entidade.UsuarioEntity;
import com.example.demo.servico.ListaService;
import com.example.demo.servico.ListaItemService;
import com.example.demo.servico.ItemService;
import com.example.demo.servico.UsuarioService;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/listas")
public class ListaController {

    private final ListaService listaService;
    private final ListaItemService listaItemService;
    private final ItemService itemService;
    private final UsuarioService usuarioService;

    public ListaController(
            ListaService listaService,
            ListaItemService listaItemService,
            ItemService itemService,
            UsuarioService usuarioService) {

        this.listaService = listaService;
        this.listaItemService = listaItemService;
        this.itemService = itemService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listar(Model model, HttpSession session) {

        Integer usuarioId = (Integer) session.getAttribute("usuarioLogado");

        if (usuarioId == null) {
            return "redirect:/";
        }

        model.addAttribute("listas", listaService.listarPorUsuario(usuarioId));

        return "listas";
    }

    @PostMapping("/cadastrar")
    public String cadastrar(
            @RequestParam String nome,
            HttpSession session) {

        Integer usuarioId = (Integer) session.getAttribute("usuarioLogado");

        if (usuarioId == null) {
            return "redirect:/";
        }

        Optional<UsuarioEntity> usuario = usuarioService.buscarPorId(usuarioId);

        if (usuario.isEmpty()) {
            session.invalidate();
            return "redirect:/";
        }

        ListaEntity lista = new ListaEntity();
        lista.setNome(nome);
        lista.setUsuario(usuario.get());

        listaService.cadastrar(lista);

        return "redirect:/listas";
    }

    @GetMapping("/{id}/itens")
    public String abrirLista(
            @PathVariable Integer id,
            Model model,
            HttpSession session) {

        Integer usuarioId = (Integer) session.getAttribute("usuarioLogado");

        if (usuarioId == null) {
            return "redirect:/";
        }

        Optional<ListaEntity> resultado = listaService.listarPorUsuario(usuarioId)
                .stream()
                .filter(lista -> lista.getId().equals(id))
                .findFirst();

        if (resultado.isEmpty()) {
            return "redirect:/listas";
        }

        model.addAttribute("lista", resultado.get());
        model.addAttribute("itens", listaItemService.listarPorLista(id));

        return "registro-lista";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(
            @PathVariable Integer id,
            HttpSession session) {

        Integer usuarioId = (Integer) session.getAttribute("usuarioLogado");

        if (usuarioId == null) {
            return "redirect:/";
        }

        Optional<ListaEntity> resultado = listaService.listarPorUsuario(usuarioId)
                .stream()
                .filter(lista -> lista.getId().equals(id))
                .findFirst();

        if (resultado.isEmpty()) {
            return "redirect:/listas";
        }

        listaItemService.listarPorLista(id).forEach(registro -> {
            listaItemService.excluir(registro.getId());
            itemService.excluir(registro.getItem().getId());
        });

        listaService.excluir(id);

        return "redirect:/listas";
    }
}