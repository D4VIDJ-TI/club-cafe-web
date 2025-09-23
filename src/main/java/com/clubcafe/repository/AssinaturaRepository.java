package com.clubcafe.repository;

import com.clubcafe.model.Assinatura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AssinaturaRepository extends JpaRepository<Assinatura, Long> {
    
    // Encontrar assinatura por tipo de plano
    Optional<Assinatura> findByTipoPlano(String tipoPlano);
    
    // Listar assinaturas ativas
    List<Assinatura> findByAtivoTrue();
    
    // Listar assinaturas inativas
    List<Assinatura> findByAtivoFalse();
    
    // Buscar assinaturas com valor maior que
    List<Assinatura> findByValorMensalGreaterThanEqual(java.math.BigDecimal valor);
    
    // Buscar assinaturas com valor menor que
    List<Assinatura> findByValorMensalLessThanEqual(java.math.BigDecimal valor);
    
    // Ordenar assinaturas por valor (crescente)
    List<Assinatura> findAllByOrderByValorMensalAsc();
    
    // Ordenar assinaturas por valor (decrescente)
    List<Assinatura> findAllByOrderByValorMensalDesc();
    
    // Query personalizada para buscar assinaturas populares (com mais clientes)
    @Query("SELECT a FROM Assinatura a WHERE a.ativo = true ORDER BY a.valorMensal ASC")
    List<Assinatura> findPlanosAtivosOrdenadosPorValor();
    
    // Contar assinaturas ativas
    long countByAtivoTrue();
}