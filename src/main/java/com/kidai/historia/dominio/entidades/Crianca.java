package com.kidai.historia.dominio.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

/**
 * Entidade que representa uma Criança no domínio da aplicação
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Entity
@Table(name = "criancas")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Crianca {

    @Id
    @Column(name = "id", length = 191)
    private String id;

    @Column(name = "nome", nullable = false)
    @NotBlank(message = "O nome da criança é obrigatório")
    @Size(max = 255, message = "O nome deve ter no máximo 255 caracteres")
    private String nome;

    @Column(name = "data_nascimento", nullable = false)
    @NotNull(message = "A data de nascimento é obrigatória")
    @Past(message = "A data de nascimento deve ser no passado")
    private LocalDate dataNascimento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    @NotNull(message = "O usuário responsável é obrigatório")
    private Usuario usuario;

    @CreatedDate
    @Column(name = "criada_em", nullable = false, updatable = false)
    private LocalDateTime criadaEm;

    @LastModifiedDate
    @Column(name = "atualizada_em")
    private LocalDateTime atualizadaEm;

    /**
     * Calcula a idade atual da criança em anos
     * 
     * @return idade em anos
     */
    public int calcularIdadeEmAnos() {
        if (dataNascimento == null) {
            return 0;
        }
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }

    /**
     * Determina a faixa etária da criança baseada na idade
     * 
     * @return faixa etária como string
     */
    public String determinarFaixaEtaria() {
        int idade = calcularIdadeEmAnos();
        
        if (idade >= 3 && idade <= 5) {
            return "3-5 anos";
        } else if (idade >= 6 && idade <= 8) {
            return "6-8 anos";
        } else if (idade >= 9 && idade <= 12) {
            return "9-12 anos";
        } else {
            return "Outras idades";
        }
    }

    /**
     * Verifica se a criança está na faixa etária especificada
     * 
     * @param faixaEtaria faixa etária para verificar
     * @return true se está na faixa, false caso contrário
     */
    public boolean estaNaFaixaEtaria(String faixaEtaria) {
        return determinarFaixaEtaria().equals(faixaEtaria);
    }

    /**
     * Verifica se a criança pode ler histórias da faixa etária especificada
     * 
     * @param faixaEtariaHistoria faixa etária da história
     * @return true se pode ler, false caso contrário
     */
    public boolean podeLerHistoriaDaFaixaEtaria(String faixaEtariaHistoria) {
        String faixaCrianca = determinarFaixaEtaria();
        
        // Criança pode ler histórias da sua faixa ou de faixas menores
        if (faixaCrianca.equals("6-8 anos")) {
            return faixaEtariaHistoria.equals("3-5 anos") || faixaEtariaHistoria.equals("6-8 anos");
        } else if (faixaCrianca.equals("9-12 anos")) {
            return faixaEtariaHistoria.equals("3-5 anos") || 
                   faixaEtariaHistoria.equals("6-8 anos") || 
                   faixaEtariaHistoria.equals("9-12 anos");
        }
        
        return faixaCrianca.equals(faixaEtariaHistoria);
    }
}
