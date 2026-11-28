package com.example.demo.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PaginaController {

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @GetMapping("/principal")
    public String principal(HttpSession session) {

        Integer usuarioId = (Integer) session.getAttribute("usuarioLogado");

        if (usuarioId == null) {
            return "redirect:/";
        }

        return "principal";
    }
}