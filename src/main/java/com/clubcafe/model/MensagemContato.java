package com.clubcafe.model;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mensagens_contato")
public class MensagemContato {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 100, message = "Nome deve ter entre 2 e 100 caracteres")
    @Column(name = "nome", nullable = false, length = 100)
    private String nome;
    
    @Email(message = "E-mail deve ser válido")
    @NotBlank(message = "E-mail é obrigatório")
    @Column(name = "email", nullable = false, length = 100)
    private String email;
    
    @NotBlank(message = "Assunto é obrigatório")
    @Size(max = 200, message = "Assunto deve ter no máximo 200 caracteres")
    @Column(name = "assunto", nullable = false, length = 200)
    private String assunto;
    
    @NotBlank(message = "Mensagem é obrigatória")
    @Size(min = 10, max = 1000, message = "Mensagem deve ter entre 10 e 1000 caracteres")
    @Column(name = "mensagem", nullable = false, length = 1000)
    private String mensagem;
    
    @Column(name = "data_envio")
    private LocalDateTime dataEnvio;
    
    @Column(name = "lida")
    private Boolean lida = false;
    
    @Column(name = "respondida")
    private Boolean respondida = false;
    
    // Construtores
    public MensagemContato() {
        this.dataEnvio = LocalDateTime.now();
        this.lida = false;
        this.respondida = false;
    }
    
    public MensagemContato(String nome, String email, String assunto, String mensagem) {
        this();
        this.nome = nome;
        this.email = email;
        this.assunto = assunto;
        this.mensagem = mensagem;
    }
    
    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getAssunto() { return assunto; }
    public void setAssunto(String assunto) { this.assunto = assunto; }
    
    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
    
    public LocalDateTime getDataEnvio() { return dataEnvio; }
    public void setDataEnvio(LocalDateTime dataEnvio) { this.dataEnvio = dataEnvio; }
    
    public Boolean getLida() { return lida; }
    public void setLida(Boolean lida) { this.lida = lida; }
    
    public Boolean getRespondida() { return respondida; }
    public void setRespondida(Boolean respondida) { this.respondida = respondida; }
    
    @Override
    public String toString() {
        return "MensagemContato{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", assunto='" + assunto + '\'' +
                ", dataEnvio=" + dataEnvio +
                ", lida=" + lida +
                '}';
    }
}