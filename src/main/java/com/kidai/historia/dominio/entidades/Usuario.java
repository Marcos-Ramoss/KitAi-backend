package com.kidai.historia.dominio.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Entidade que representa um Usuário no domínio da aplicação
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Entity
@Table(name = "usuarios")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Usuario {

    @Id
    @Column(name = "id", length = 191)
    private String id;

    @Column(name = "email", unique = true, nullable = false, length = 191)
    @NotBlank(message = "O email é obrigatório")
    @Email(message = "O email deve ter um formato válido")
    @Size(max = 191, message = "O email deve ter no máximo 191 caracteres")
    private String email;

    @Column(name = "nome")
    @Size(max = 255, message = "O nome deve ter no máximo 255 caracteres")
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(name = "papel")
    @Builder.Default
    private PapelUsuario papel = PapelUsuario.RESPONSAVEL;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Crianca> criancas;

    @CreatedDate
    @Column(name = "criado_em", nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    @LastModifiedDate
    @Column(name = "atualizado_em")
    private LocalDateTime atualizadoEm;

    /**
     * Enum que define os papéis possíveis para um usuário
     */
    public enum PapelUsuario {
        ADMINISTRADOR("ADMIN"),
        RESPONSAVEL("PARENT");

        private final String valor;

        PapelUsuario(String valor) {
            this.valor = valor;
        }

        public String getValor() {
            return valor;
        }
    }

    /**
     * Verifica se o usuário é um administrador
     * 
     * @return true se é administrador, false caso contrário
     */
    public boolean ehAdministrador() {
        return PapelUsuario.ADMINISTRADOR.equals(this.papel);
    }

    /**
     * Verifica se o usuário é um responsável
     * 
     * @return true se é responsável, false caso contrário
     */
    public boolean ehResponsavel() {
        return PapelUsuario.RESPONSAVEL.equals(this.papel);
    }

    /**
     * Adiciona uma criança ao usuário
     * 
     * @param crianca criança a ser adicionada
     */
    public void adicionarCrianca(Crianca crianca) {
        if (this.criancas != null) {
            this.criancas.add(crianca);
            crianca.setUsuario(this);
        }
    }

    /**
     * Remove uma criança do usuário
     * 
     * @param crianca criança a ser removida
     */
    public void removerCrianca(Crianca crianca) {
        if (this.criancas != null) {
            this.criancas.remove(crianca);
            crianca.setUsuario(null);
        }
    }
}
