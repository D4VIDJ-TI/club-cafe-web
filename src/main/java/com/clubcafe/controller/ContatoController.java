package com.clubcafe.controller;

import com.clubcafe.model.MensagemContato;
import com.clubcafe.service.MensagemContatoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;

@Controller
@RequestMapping("/contato")
public class ContatoController {

    @Autowired
    private MensagemContatoService mensagemService;

    // Exibir formulário de contato
    @GetMapping
    public String mostrarFormularioContato(Model model) {
        model.addAttribute("mensagemContato", new MensagemContato());
        model.addAttribute("titulo", "Contato - Caféina Club");
        return "contato";
    }

    // Processar mensagem de contato
    @PostMapping("/enviar")
    public String enviarMensagem(@Valid @ModelAttribute("mensagemContato") MensagemContato mensagem,
                                BindingResult result,
                                Model model,
                                RedirectAttributes redirectAttributes) {
        
        // Verificar erros de validação
        if (result.hasErrors()) {
            model.addAttribute("titulo", "Contato - Caféina Club");
            model.addAttribute("erro", "Por favor, corrija os erros abaixo:");
            return "contato";
        }

        try {
            // Salvar mensagem
            MensagemContato mensagemSalva = mensagemService.salvarMensagem(mensagem);
            
            // Mensagem de sucesso
            redirectAttributes.addFlashAttribute("sucesso", 
                "Mensagem enviada com sucesso! Retornaremos em breve.");
            
            return "redirect:/contato/sucesso";
            
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("titulo", "Contato - Caféina Club");
            return "contato";
        } catch (Exception e) {
            model.addAttribute("erro", "Erro ao enviar mensagem. Tente novamente.");
            model.addAttribute("titulo", "Contato - Caféina Club");
            return "contato";
        }
    }

    // Página de sucesso após contato
    @GetMapping("/sucesso")
    public String sucessoContato(Model model) {
        model.addAttribute("titulo", "Mensagem Enviada - Caféina Club");
        model.addAttribute("mensagem", "Sua mensagem foi enviada com sucesso! Retornaremos em breve.");
        return "sucesso";
    }

    // Área administrativa - Listar mensagens
    @GetMapping("/mensagens")
    public String listarMensagens(Model model) {
        model.addAttribute("mensagens", mensagemService.listarTodas());
        model.addAttribute("naoLidas", mensagemService.contarMensagensNaoLidas());
        model.addAttribute("titulo", "Mensagens de Contato - Caféina Club");
        return "admin/contato-listar";
    }

    // Visualizar mensagem
    @GetMapping("/mensagens/{id}")
    public String visualizarMensagem(@PathVariable Long id, Model model) {
        MensagemContato mensagem = mensagemService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Mensagem não encontrada: " + id));
        
        // Marcar como lida
        mensagemService.marcarComoLida(id);
        
        model.addAttribute("mensagem", mensagem);
        model.addAttribute("titulo", "Mensagem - Caféina Club");
        return "admin/contato-visualizar";
    }

    // Marcar como respondida
    @PostMapping("/mensagens/{id}/responder")
    public String marcarComoRespondida(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            mensagemService.marcarComoRespondida(id);
            redirectAttributes.addFlashAttribute("sucesso", "Mensagem marcada como respondida!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao processar: " + e.getMessage());
        }
        return "redirect:/contato/mensagens";
    }

    // Deletar mensagem
    @PostMapping("/mensagens/{id}/deletar")
    public String deletarMensagem(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            mensagemService.deletarMensagem(id);
            redirectAttributes.addFlashAttribute("sucesso", "Mensagem deletada com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao deletar mensagem: " + e.getMessage());
        }
        return "redirect:/contato/mensagens";
    }
}