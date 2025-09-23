package com.clubcafe.controller;

import com.clubcafe.model.Assinatura;
import com.clubcafe.service.AssinaturaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private AssinaturaService assinaturaService;

    // Página inicial
    @GetMapping("/")
    public String home(Model model) {
        // Inicializar assinaturas padrão (se necessário)
        assinaturaService.inicializarAssinaturasPadrao();
        
        // Buscar planos ativos para exibir na home
        List<Assinatura> planosAtivos = assinaturaService.listarPlanosAtivosOrdenados();
        model.addAttribute("planos", planosAtivos);
        model.addAttribute("titulo", "Caféina Club - Clube de Assinatura de Cafés");
        
        return "index";
    }

    // Página de planos de assinatura
    @GetMapping("/assinatura")
    public String assinatura(Model model) {
        List<Assinatura> planosAtivos = assinaturaService.listarPlanosAtivosOrdenados();
        model.addAttribute("planos", planosAtivos);
        model.addAttribute("titulo", "Planos de Assinatura - Caféina Club");
        
        return "assinatura";
    }

    // Página de cadastro
    @GetMapping("/cadastro")
    public String cadastro(Model model) {
        List<Assinatura> planosAtivos = assinaturaService.listarPlanosAtivosOrdenados();
        model.addAttribute("planos", planosAtivos);
        model.addAttribute("titulo", "Cadastro - Caféina Club");
        
        return "cadastro";
    }

    // Página de sucesso após cadastro
    @GetMapping("/cadastro/sucesso")
    public String cadastroSucesso(Model model) {
        model.addAttribute("titulo", "Cadastro Realizado com Sucesso - Caféina Club");
        model.addAttribute("mensagem", "Seu cadastro foi realizado com sucesso! Em breve entraremos em contato.");
        return "sucesso";
    }

    // Página sobre
    @GetMapping("/sobre")
    public String sobre(Model model) {
        model.addAttribute("titulo", "Sobre Nós - Caféina Club");
        return "sobre";
    }
}