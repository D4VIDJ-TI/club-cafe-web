package com.clubcafe.controller;

import com.clubcafe.model.Cliente;
import com.clubcafe.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    // Formulário de cadastro
    @GetMapping("/novo")
    public String mostrarFormularioCadastro(Model model) {
        model.addAttribute("cliente", new Cliente());
        model.addAttribute("titulo", "Cadastro de Cliente - Caféina Club");
        return "cadastro";
    }

    // Processar cadastro
    @PostMapping("/salvar")
    public String salvarCliente(@Valid @ModelAttribute("cliente") Cliente cliente,
                               BindingResult result,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        
        // Verificar erros de validação
        if (result.hasErrors()) {
            model.addAttribute("titulo", "Cadastro de Cliente - Caféina Club");
            model.addAttribute("erro", "Por favor, corrija os erros abaixo:");
            return "cadastro";
        }

        try {
            // Salvar cliente
            Cliente clienteSalvo = clienteService.salvarCliente(cliente);
            
            // Adicionar mensagem de sucesso
            redirectAttributes.addFlashAttribute("sucesso", 
                "Cadastro realizado com sucesso! Bem-vindo(a) " + clienteSalvo.getNome() + "!");
            
            return "redirect:/clientes/sucesso";
            
        } catch (IllegalArgumentException e) {
            // Capturar erros de negócio (email duplicado, etc)
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("titulo", "Cadastro de Cliente - Caféina Club");
            return "cadastro";
        } catch (Exception e) {
            // Erro genérico
            model.addAttribute("erro", "Erro ao processar cadastro. Tente novamente.");
            model.addAttribute("titulo", "Cadastro de Cliente - Caféina Club");
            return "cadastro";
        }
    }

    // Página de sucesso
    @GetMapping("/sucesso")
    public String sucessoCadastro(Model model) {
        model.addAttribute("titulo", "Cadastro Realizado com Sucesso - Caféina Club");
        return "sucesso-cadastro";
    }

    // Listar clientes (área administrativa)
    @GetMapping("/listar")
    public String listarClientes(Model model) {
        model.addAttribute("clientes", clienteService.listarAtivos());
        model.addAttribute("titulo", "Lista de Clientes - Caféina Club");
        return "admin/clientes-listar";
    }

    // Editar cliente
    @GetMapping("/editar/{id}")
    public String editarCliente(@PathVariable Long id, Model model) {
        Cliente cliente = clienteService.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado: " + id));
        
        model.addAttribute("cliente", cliente);
        model.addAttribute("titulo", "Editar Cliente - Caféina Club");
        return "admin/clientes-editar";
    }

    // Atualizar cliente
    @PostMapping("/atualizar/{id}")
    public String atualizarCliente(@PathVariable Long id,
                                  @Valid @ModelAttribute("cliente") Cliente cliente,
                                  BindingResult result,
                                  Model model,
                                  RedirectAttributes redirectAttributes) {
        
        if (result.hasErrors()) {
            model.addAttribute("titulo", "Editar Cliente - Caféina Club");
            return "admin/clientes-editar";
        }

        try {
            clienteService.atualizarCliente(id, cliente);
            redirectAttributes.addFlashAttribute("sucesso", "Cliente atualizado com sucesso!");
            return "redirect:/clientes/listar";
            
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            model.addAttribute("titulo", "Editar Cliente - Caféina Club");
            return "admin/clientes-editar";
        }
    }

    // Desativar cliente
    @PostMapping("/desativar/{id}")
    public String desativarCliente(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            clienteService.desativarCliente(id);
            redirectAttributes.addFlashAttribute("sucesso", "Cliente desativado com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao desativar cliente: " + e.getMessage());
        }
        return "redirect:/clientes/listar";
    }

    // API para verificar se email existe (usado pelo JavaScript)
    @GetMapping("/verificar-email")
    @ResponseBody
    public String verificarEmail(@RequestParam String email) {
        boolean existe = clienteService.emailExiste(email);
        return existe ? "EXISTE" : "DISPONIVEL";
    }

    // API para verificar se telefone existe
    @GetMapping("/verificar-telefone")
    @ResponseBody
    public String verificarTelefone(@RequestParam String telefone) {
        boolean existe = clienteService.telefoneExiste(telefone);
        return existe ? "EXISTE" : "DISPONIVEL";
    }
}