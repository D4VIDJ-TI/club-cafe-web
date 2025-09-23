package com.clubcafe.service;

import com.clubcafe.model.Assinatura;
import com.clubcafe.repository.AssinaturaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class AssinaturaService {

    @Autowired
    private AssinaturaRepository assinaturaRepository;

    // Salvar assinatura
    public Assinatura salvarAssinatura(Assinatura assinatura) {
        if (assinatura.getTipoPlano() == null || assinatura.getTipoPlano().trim().isEmpty()) {
            throw new IllegalArgumentException("Tipo de plano é obrigatório");
        }
        
        if (assinatura.getValorMensal() == null || assinatura.getValorMensal().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor mensal deve ser maior que zero");
        }

        return assinaturaRepository.save(assinatura);
    }

    // Buscar assinatura por ID
    public Optional<Assinatura> buscarPorId(Long id) {
        return assinaturaRepository.findById(id);
    }

    // Buscar assinatura por tipo de plano
    public Optional<Assinatura> buscarPorTipoPlano(String tipoPlano) {
        return assinaturaRepository.findByTipoPlano(tipoPlano.toUpperCase());
    }

    // Listar todas as assinaturas
    public List<Assinatura> listarTodas() {
        return assinaturaRepository.findAll();
    }

    // Listar assinaturas ativas
    public List<Assinatura> listarAtivas() {
        return assinaturaRepository.findByAtivoTrue();
    }

    // Listar assinaturas ordenadas por valor (crescente)
    public List<Assinatura> listarPorValorCrescente() {
        return assinaturaRepository.findAllByOrderByValorMensalAsc();
    }

    // Listar assinaturas ordenadas por valor (decrescente)
    public List<Assinatura> listarPorValorDecrescente() {
        return assinaturaRepository.findAllByOrderByValorMensalDesc();
    }

    // Listar planos ativos ordenados por valor
    public List<Assinatura> listarPlanosAtivosOrdenados() {
        return assinaturaRepository.findPlanosAtivosOrdenadosPorValor();
    }

    // Atualizar assinatura
    public Assinatura atualizarAssinatura(Long id, Assinatura assinaturaAtualizada) {
        return assinaturaRepository.findById(id)
                .map(assinatura -> {
                    assinatura.setTipoPlano(assinaturaAtualizada.getTipoPlano());
                    assinatura.setValorMensal(assinaturaAtualizada.getValorMensal());
                    assinatura.setDescricao(assinaturaAtualizada.getDescricao());
                    assinatura.setBeneficios(assinaturaAtualizada.getBeneficios());
                    assinatura.setAtivo(assinaturaAtualizada.getAtivo());
                    return assinaturaRepository.save(assinatura);
                })
                .orElseThrow(() -> new IllegalArgumentException("Assinatura não encontrada com ID: " + id));
    }

    // Ativar assinatura
    public void ativarAssinatura(Long id) {
        assinaturaRepository.findById(id)
                .ifPresent(assinatura -> {
                    assinatura.setAtivo(true);
                    assinaturaRepository.save(assinatura);
                });
    }

    // Desativar assinatura
    public void desativarAssinatura(Long id) {
        assinaturaRepository.findById(id)
                .ifPresent(assinatura -> {
                    assinatura.setAtivo(false);
                    assinaturaRepository.save(assinatura);
                });
    }

    // Deletar assinatura
    public void deletarAssinatura(Long id) {
        if (!assinaturaRepository.existsById(id)) {
            throw new IllegalArgumentException("Assinatura não encontrada com ID: " + id);
        }
        assinaturaRepository.deleteById(id);
    }

    // Buscar assinaturas com valor maior ou igual
    public List<Assinatura> buscarComValorMaiorOuIgual(BigDecimal valor) {
        return assinaturaRepository.findByValorMensalGreaterThanEqual(valor);
    }

    // Buscar assinaturas com valor menor ou igual
    public List<Assinatura> buscarComValorMenorOuIgual(BigDecimal valor) {
        return assinaturaRepository.findByValorMensalLessThanEqual(valor);
    }

    // Contar assinaturas ativas
    public long contarAssinaturasAtivas() {
        return assinaturaRepository.countByAtivoTrue();
    }

    // Inicializar assinaturas padrão (para desenvolvimento)
    public void inicializarAssinaturasPadrao() {
        // Verificar se já existem assinaturas
        if (assinaturaRepository.count() == 0) {
            // Plano STANDARD
            Assinatura standard = new Assinatura();
            standard.setTipoPlano("STANDARD");
            standard.setValorMensal(new BigDecimal("120.00"));
            standard.setDescricao("Plano Standard - Ideal para iniciantes");
            standard.setBeneficios("1 Exótico + 1 Clássico + 2 Aleatórios de 250g + Suporte prioritário");
            assinaturaRepository.save(standard);

            // Plano PREMIUM
            Assinatura premium = new Assinatura();
            premium.setTipoPlano("PREMIUM");
            premium.setValorMensal(new BigDecimal("150.00"));
            premium.setDescricao("Plano Premium - Experiência completa");
            premium.setBeneficios("1 Exótico + 2 Clássicos + 1 Microlote + Frete grátis");
            assinaturaRepository.save(premium);
        }
    }
}