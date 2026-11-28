package com.example.demo.controller;

import com.example.demo.entidade.UsuarioEntity;
import com.example.demo.servico.UsuarioService;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/cadastro")
    public String exibirCadastro(org.springframework.ui.Model model) {
        model.addAttribute("usuario", new UsuarioEntity());
        return "registro";
    }

    @PostMapping("/cadastrar")
    public String cadastrar(
            @ModelAttribute UsuarioEntity usuario,
            RedirectAttributes atributos) {

        if (usuarioService.buscarPorEmail(usuario.getEmail()).isPresent()) {
            return "redirect:/usuarios/cadastro?erro=email";
        }

        usuarioService.cadastrar(usuario);

        return "redirect:/";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String senha,
            HttpSession session) {

        Optional<UsuarioEntity> usuario =
                usuarioService.buscarPorEmail(email);

        if (usuario.isPresent()
                && usuario.get().getSenha().equals(senha)) {

            session.setAttribute("usuarioLogado", usuario.get().getId());

            return "redirect:/principal";
        }

        return "redirect:/?erro=login";
    }

    @GetMapping("/sair")
    public String sair(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}