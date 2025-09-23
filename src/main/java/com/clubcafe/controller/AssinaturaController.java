package com.clubcafe.controller;

import com.clubcafe.model.Assinatura;
import com.clubcafe.service.AssinaturaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/assinaturas")
public class AssinaturaController {

    @Autowired
    private AssinaturaService assinaturaService;

    // Listar assinaturas para seleção
    @GetMapping
    public String listarAssinaturas(Model model) {
        List<Assinatura> assinaturas = assinaturaService.listarPlanosAtivosOrdenados();
        model.addAttribute("assinaturas", assinaturas);
        model.addAttribute("titulo", "Planos de Assinatura - Caféina Club");
        return "assinatura";
    }

    // Detalhes de um plano específico
    @GetMapping("/{id}")
    public String detalhesAssinatura(@PathVariable Long id, Model model) {
        Assinatura assinatura = assinaturaService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Plano não encontrado: " + id));
        
        model.addAttribute("assinatura", assinatura);
        model.addAttribute("titulo", assinatura.getTipoPlano() + " - Caféina Club");
        return "assinatura-detalhes";
    }

    // Área administrativa - Listar todas as assinaturas
    @GetMapping("/admin")
    public String listarTodasAssinaturas(Model model) {
        model.addAttribute("assinaturas", assinaturaService.listarTodas());
        model.addAttribute("titulo", "Gerenciar Assinaturas - Caféina Club");
        return "admin/assinaturas-listar";
    }

    // Formulário para nova assinatura
    @GetMapping("/admin/nova")
    public String novaAssinatura(Model model) {
        model.addAttribute("assinatura", new Assinatura());
        model.addAttribute("titulo", "Nova Assinatura - Caféina Club");
        return "admin/assinaturas-form";
    }

    // Salvar nova assinatura
    @PostMapping("/admin/salvar")
    public String salvarAssinatura(@ModelAttribute Assinatura assinatura, Model model) {
        try {
            assinaturaService.salvarAssinatura(assinatura);
            model.addAttribute("sucesso", "Assinatura salva com sucesso!");
            return "redirect:/assinaturas/admin";
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("assinatura", assinatura);
            model.addAttribute("titulo", "Nova Assinatura - Caféina Club");
            return "admin/assinaturas-form";
        }
    }

    // Editar assinatura
    @GetMapping("/admin/editar/{id}")
    public String editarAssinatura(@PathVariable Long id, Model model) {
        Assinatura assinatura = assinaturaService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Assinatura não encontrada: " + id));
        
        model.addAttribute("assinatura", assinatura);
        model.addAttribute("titulo", "Editar Assinatura - Caféina Club");
        return "admin/assinaturas-form";
    }

    // Atualizar assinatura
    @PostMapping("/admin/atualizar/{id}")
    public String atualizarAssinatura(@PathVariable Long id, 
                                     @ModelAttribute Assinatura assinatura, 
                                     Model model) {
        try {
            assinaturaService.atualizarAssinatura(id, assinatura);
            model.addAttribute("sucesso", "Assinatura atualizada com sucesso!");
            return "redirect:/assinaturas/admin";
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("assinatura", assinatura);
            model.addAttribute("titulo", "Editar Assinatura - Caféina Club");
            return "admin/assinaturas-form";
        }
    }

    // Ativar/Desativar assinatura
    @PostMapping("/admin/toggle-ativo/{id}")
    public String toggleAtivo(@PathVariable Long id, Model model) {
        Assinatura assinatura = assinaturaService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Assinatura não encontrada: " + id));
        
        if (assinatura.getAtivo()) {
            assinaturaService.desativarAssinatura(id);
            model.addAttribute("sucesso", "Assinatura desativada com sucesso!");
        } else {
            assinaturaService.ativarAssinatura(id);
            model.addAttribute("sucesso", "Assinatura ativada com sucesso!");
        }
        
        return "redirect:/assinaturas/admin";
    }

    // API para buscar assinatura por tipo
    @GetMapping("/api/por-tipo")
    @ResponseBody
    public Assinatura buscarPorTipo(@RequestParam String tipo) {
        return assinaturaService.buscarPorTipoPlano(tipo)
                .orElseThrow(() -> new IllegalArgumentException("Plano não encontrado: " + tipo));
    }

    // API para listar assinaturas ativas
    @GetMapping("/api/ativas")
    @ResponseBody
    public List<Assinatura> listarAtivas() {
        return assinaturaService.listarAtivas();
    }
}