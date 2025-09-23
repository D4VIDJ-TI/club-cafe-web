package com.clubcafe.repository;

import com.clubcafe.model.MensagemContato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MensagemContatoRepository extends JpaRepository<MensagemContato, Long> {
    
    // Listar mensagens não lidas
    List<MensagemContato> findByLidaFalse();
    
    // Listar mensagens lidas
    List<MensagemContato> findByLidaTrue();
    
    // Listar mensagens respondidas
    List<MensagemContato> findByRespondidaTrue();
    
    // Listar mensagens não respondidas
    List<MensagemContato> findByRespondidaFalse();
    
    // Buscar mensagens por email
    List<MensagemContato> findByEmail(String email);
    
    // Buscar mensagens por assunto (contendo)
    List<MensagemContato> findByAssuntoContainingIgnoreCase(String assunto);
    
    // Ordenar mensagens por data (mais recentes primeiro)
    List<MensagemContato> findAllByOrderByDataEnvioDesc();
    
    // Ordenar mensagens por data (mais antigas primeiro)
    List<MensagemContato> findAllByOrderByDataEnvioAsc();
    
    // Query personalizada para mensagens de um período
    @Query("SELECT m FROM MensagemContato m WHERE m.dataEnvio BETWEEN :dataInicio AND :dataFim")
    List<MensagemContato> findMensagensPorPeriodo(@Param("dataInicio") LocalDateTime dataInicio, 
                                                 @Param("dataFim") LocalDateTime dataFim);
    
    // Contar mensagens não lidas
    long countByLidaFalse();
    
    // Contar mensagens não respondidas
    long countByRespondidaFalse();
}