package com.clubcafe.service;

import com.clubcafe.model.Cliente;
import com.clubcafe.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    // Salvar cliente com validações
    public Cliente salvarCliente(Cliente cliente) {
        // Validações básicas
        if (cliente.getNome() == null || cliente.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do cliente é obrigatório");
        }
        
        if (cliente.getEmail() == null || cliente.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email do cliente é obrigatório");
        }
        
        if (cliente.getTelefone() == null || cliente.getTelefone().trim().isEmpty()) {
            throw new IllegalArgumentException("Telefone do cliente é obrigatório");
        }

        // Verificar se email já existe
        if (clienteRepository.existsByEmail(cliente.getEmail())) {
            throw new IllegalArgumentException("Já existe um cliente cadastrado com este email: " + cliente.getEmail());
        }

        // Verificar se telefone já existe
        if (clienteRepository.existsByTelefone(cliente.getTelefone())) {
            throw new IllegalArgumentException("Já existe um cliente cadastrado com este telefone: " + cliente.getTelefone());
        }

        return clienteRepository.save(cliente);
    }

    // Buscar cliente por ID
    public Optional<Cliente> buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    // Buscar cliente por email
    public Optional<Cliente> buscarPorEmail(String email) {
        return clienteRepository.findByEmail(email);
    }

    // Listar todos os clientes
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    // Listar clientes ativos
    public List<Cliente> listarAtivos() {
        return clienteRepository.findByAtivoTrue();
    }

    // Buscar clientes por nome
    public List<Cliente> buscarPorNome(String nome) {
        return clienteRepository.findByNomeContainingIgnoreCase(nome);
    }

    // Atualizar cliente
    public Cliente atualizarCliente(Long id, Cliente clienteAtualizado) {
        return clienteRepository.findById(id)
                .map(cliente -> {
                    cliente.setNome(clienteAtualizado.getNome());
                    cliente.setTelefone(clienteAtualizado.getTelefone());
                    cliente.setEmail(clienteAtualizado.getEmail());
                    cliente.setEndereco(clienteAtualizado.getEndereco());
                    cliente.setFormaPagamento(clienteAtualizado.getFormaPagamento());
                    cliente.setPlanoAssinatura(clienteAtualizado.getPlanoAssinatura());
                    return clienteRepository.save(cliente);
                })
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado com ID: " + id));
    }

    // Desativar cliente (exclusão lógica)
    public void desativarCliente(Long id) {
        clienteRepository.findById(id)
                .ifPresent(cliente -> {
                    cliente.setAtivo(false);
                    clienteRepository.save(cliente);
                });
    }

    // Ativar cliente
    public void ativarCliente(Long id) {
        clienteRepository.findById(id)
                .ifPresent(cliente -> {
                    cliente.setAtivo(true);
                    clienteRepository.save(cliente);
                });
    }

    // Deletar cliente permanentemente
    public void deletarCliente(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new IllegalArgumentException("Cliente não encontrado com ID: " + id);
        }
        clienteRepository.deleteById(id);
    }

    // Contar total de clientes
    public long contarTotalClientes() {
        return clienteRepository.count();
    }

    // Contar clientes ativos
    public long contarClientesAtivos() {
        return clienteRepository.countByAtivoTrue();
    }

    // Verificar se email existe
    public boolean emailExiste(String email) {
        return clienteRepository.existsByEmail(email);
    }

    // Verificar se telefone existe
    public boolean telefoneExiste(String telefone) {
        return clienteRepository.existsByTelefone(telefone);
    }
}