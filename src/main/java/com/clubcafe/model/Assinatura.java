package com.clubcafe.model;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(name = "assinaturas")
public class Assinatura {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "tipo_plano", nullable = false)
    private String tipoPlano; // STANDARD, PREMIUM
    
    @Column(name = "valor_mensal", nullable = false)
    private BigDecimal valorMensal;
    
    @Column(name = "descricao", length = 500)
    private String descricao;
    
    @Column(name = "beneficios", length = 1000)
    private String beneficios;
    
    @Column(name = "ativo")
    private Boolean ativo = true;
    
    @Column(name = "data_criacao")
    private LocalDateTime dataCriacao;
    
    // Construtores
    public Assinatura() {
        this.dataCriacao = LocalDateTime.now();
        this.ativo = true;
    }
    
    public Assinatura(String tipoPlano, BigDecimal valorMensal, String descricao, String beneficios) {
        this();
        this.tipoPlano = tipoPlano;
        this.valorMensal = valorMensal;
        this.descricao = descricao;
        this.beneficios = beneficios;
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTipoPlano() { return tipoPlano; }
    public void setTipoPlano(String tipoPlano) { this.tipoPlano = tipoPlano; }
    
    public BigDecimal getValorMensal() { return valorMensal; }
    public void setValorMensal(BigDecimal valorMensal) { this.valorMensal = valorMensal; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public String getBeneficios() { return beneficios; }
    public void setBeneficios(String beneficios) { this.beneficios = beneficios; }
    
    public Boolean getAtivo() { return ativo; }
    public void setAtivo(Boolean ativo) { this.ativo = ativo; }
    
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
}