package com.clubcafe.repository;

import com.clubcafe.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
    // Encontrar cliente por email
    Optional<Cliente> findByEmail(String email);
    
    // Encontrar cliente por telefone
    Optional<Cliente> findByTelefone(String telefone);
    
    // Listar clientes ativos
    List<Cliente> findByAtivoTrue();
    
    // Listar clientes inativos
    List<Cliente> findByAtivoFalse();
    
    // Buscar clientes por nome (contendo o texto)
    List<Cliente> findByNomeContainingIgnoreCase(String nome);
    
    // Buscar clientes por parte do email
    List<Cliente> findByEmailContainingIgnoreCase(String email);
    
    // Contar clientes ativos
    long countByAtivoTrue();
    
    // Buscar clientes por forma de pagamento
    List<Cliente> findByFormaPagamento(String formaPagamento);
    
    // Buscar clientes por plano de assinatura
    List<Cliente> findByPlanoAssinatura(String planoAssinatura);
    
    // Query personalizada para buscar clientes cadastrados em um período
    @Query("SELECT c FROM Cliente c WHERE c.dataCadastro BETWEEN :dataInicio AND :dataFim")
    List<Cliente> findClientesPorPeriodo(@Param("dataInicio") java.time.LocalDateTime dataInicio, 
                                        @Param("dataFim") java.time.LocalDateTime dataFim);
    
    // Verificar se email já existe (para validação)
    boolean existsByEmail(String email);
    
    // Verificar se telefone já existe
    boolean existsByTelefone(String telefone);
}