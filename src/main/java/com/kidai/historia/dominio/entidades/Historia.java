package com.kidai.historia.dominio.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
 * Entidade que representa uma História Infantil no domínio da aplicação
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Entity
@Table(name = "historias")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Historia {

    @Id
    @Column(name = "id", length = 191)
    private String id;

    @Column(name = "slug", unique = true, nullable = false, length = 191)
    @NotBlank(message = "O slug da história é obrigatório")
    @Size(max = 191, message = "O slug deve ter no máximo 191 caracteres")
    private String slug;

    @Column(name = "titulo", nullable = false)
    @NotBlank(message = "O título da história é obrigatório")
    @Size(max = 255, message = "O título deve ter no máximo 255 caracteres")
    private String titulo;

    @Column(name = "autor", nullable = false)
    @NotBlank(message = "O autor da história é obrigatório")
    @Size(max = 255, message = "O nome do autor deve ter no máximo 255 caracteres")
    private String autor;

    @Column(name = "imagem_capa", nullable = false)
    @NotBlank(message = "A imagem de capa é obrigatória")
    private String imagemCapa;

    @Column(name = "licao", columnDefinition = "TEXT")
    @NotBlank(message = "A lição da história é obrigatória")
    private String licao;

    @Column(name = "faixa_etaria", length = 50)
    @NotBlank(message = "A faixa etária é obrigatória")
    private String faixaEtaria;

    @Column(name = "descricao", columnDefinition = "TEXT")
    @NotBlank(message = "A descrição da história é obrigatória")
    private String descricao;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "historia_paginas", joinColumns = @JoinColumn(name = "historia_id"))
    @Column(name = "pagina")
    private List<String> paginas;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "historia_tags", joinColumns = @JoinColumn(name = "historia_id"))
    @Column(name = "tag")
    private List<String> tags;

    @Column(name = "ativa")
    @Builder.Default
    private Boolean ativa = true;

    @CreatedDate
    @Column(name = "criada_em", nullable = false, updatable = false)
    private LocalDateTime criadaEm;

    @LastModifiedDate
    @Column(name = "atualizada_em")
    private LocalDateTime atualizadaEm;

    /**
     * Verifica se a história corresponde ao termo de busca
     * 
     * @param termoBusca termo para buscar na história
     * @return true se corresponde, false caso contrário
     */
    public boolean correspondeAoTermoBusca(String termoBusca) {
        if (termoBusca == null || termoBusca.trim().isEmpty()) {
            return true;
        }
        
        String termo = termoBusca.toLowerCase().trim();
        return titulo.toLowerCase().contains(termo) || 
               descricao.toLowerCase().contains(termo) ||
               autor.toLowerCase().contains(termo);
    }

    /**
     * Verifica se a história possui a tag especificada
     * 
     * @param tag tag para verificar
     * @return true se possui a tag, false caso contrário
     */
    public boolean possuiTag(String tag) {
        return tags != null && tags.contains(tag);
    }

    /**
     * Verifica se a história corresponde à faixa etária especificada
     * 
     * @param faixaEtaria faixa etária para verificar
     * @return true se corresponde, false caso contrário
     */
    public boolean correspondeAFaixaEtaria(String faixaEtaria) {
        if (faixaEtaria == null || faixaEtaria.trim().isEmpty()) {
            return true;
        }
        return this.faixaEtaria.equals(faixaEtaria);
    }

    /**
     * Ativa a história
     */
    public void ativar() {
        this.ativa = true;
    }

    /**
     * Desativa a história
     */
    public void desativar() {
        this.ativa = false;
    }

    /**
     * Verifica se a história está ativa
     * 
     * @return true se ativa, false caso contrário
     */
    public boolean estaAtiva() {
        return Boolean.TRUE.equals(this.ativa);
    }
}
