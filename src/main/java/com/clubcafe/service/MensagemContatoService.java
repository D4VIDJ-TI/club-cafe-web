package com.clubcafe.service;

import com.clubcafe.model.MensagemContato;
import com.clubcafe.repository.MensagemContatoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MensagemContatoService {

    @Autowired
    private MensagemContatoRepository mensagemRepository;

    // Salvar mensagem de contato
    public MensagemContato salvarMensagem(MensagemContato mensagem) {
        if (mensagem.getNome() == null || mensagem.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        
        if (mensagem.getEmail() == null || mensagem.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email é obrigatório");
        }
        
        if (mensagem.getAssunto() == null || mensagem.getAssunto().trim().isEmpty()) {
            throw new IllegalArgumentException("Assunto é obrigatório");
        }
        
        if (mensagem.getMensagem() == null || mensagem.getMensagem().trim().isEmpty()) {
            throw new IllegalArgumentException("Mensagem é obrigatória");
        }

        return mensagemRepository.save(mensagem);
    }

    // Buscar mensagem por ID
    public Optional<MensagemContato> buscarPorId(Long id) {
        return mensagemRepository.findById(id);
    }

    // Listar todas as mensagens
    public List<MensagemContato> listarTodas() {
        return mensagemRepository.findAllByOrderByDataEnvioDesc();
    }

    // Listar mensagens não lidas
    public List<MensagemContato> listarNaoLidas() {
        return mensagemRepository.findByLidaFalse();
    }

    // Listar mensagens lidas
    public List<MensagemContato> listarLidas() {
        return mensagemRepository.findByLidaTrue();
    }

    // Listar mensagens não respondidas
    public List<MensagemContato> listarNaoRespondidas() {
        return mensagemRepository.findByRespondidaFalse();
    }

    // Buscar mensagens por email
    public List<MensagemContato> buscarPorEmail(String email) {
        return mensagemRepository.findByEmail(email);
    }

    // Buscar mensagens por assunto
    public List<MensagemContato> buscarPorAssunto(String assunto) {
        return mensagemRepository.findByAssuntoContainingIgnoreCase(assunto);
    }

    // Marcar mensagem como lida
    public void marcarComoLida(Long id) {
        mensagemRepository.findById(id)
                .ifPresent(mensagem -> {
                    mensagem.setLida(true);
                    mensagemRepository.save(mensagem);
                });
    }

    // Marcar mensagem como respondida
    public void marcarComoRespondida(Long id) {
        mensagemRepository.findById(id)
                .ifPresent(mensagem -> {
                    mensagem.setRespondida(true);
                    mensagemRepository.save(mensagem);
                });
    }

    // Deletar mensagem
    public void deletarMensagem(Long id) {
        if (!mensagemRepository.existsById(id)) {
            throw new IllegalArgumentException("Mensagem não encontrada com ID: " + id);
        }
        mensagemRepository.deleteById(id);
    }

    // Contar mensagens não lidas
    public long contarMensagensNaoLidas() {
        return mensagemRepository.countByLidaFalse();
    }

    // Contar mensagens não respondidas
    public long contarMensagensNaoRespondidas() {
        return mensagemRepository.countByRespondidaFalse();
    }

    // Obter estatísticas
    public String obterEstatisticas() {
        long total = mensagemRepository.count();
        long naoLidas = mensagemRepository.countByLidaFalse();
        long naoRespondidas = mensagemRepository.countByRespondidaFalse();
        
        return String.format("Total: %d | Não lidas: %d | Não respondidas: %d", 
                           total, naoLidas, naoRespondidas);
    }
}