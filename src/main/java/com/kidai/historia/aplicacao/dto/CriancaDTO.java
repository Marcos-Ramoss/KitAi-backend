package com.kidai.historia.aplicacao.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

/**
 * DTO para transferência de dados de Criança
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dados de uma criança")
public class CriancaDTO {

    @Schema(description = "Identificador único da criança", example = "child-001")
    private String id;

    @Schema(description = "Nome da criança", example = "Maria Silva")
    @NotBlank(message = "O nome da criança é obrigatório")
    @Size(max = 255, message = "O nome deve ter no máximo 255 caracteres")
    private String nome;

    @Schema(description = "Data de nascimento da criança", example = "2018-05-15")
    @NotNull(message = "A data de nascimento é obrigatória")
    @Past(message = "A data de nascimento deve ser no passado")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataNascimento;

    @Schema(description = "Identificador do usuário responsável", example = "user-001")
    @NotBlank(message = "O usuário responsável é obrigatório")
    private String usuarioId;

    @Schema(description = "Nome do usuário responsável", example = "João Silva")
    private String nomeResponsavel;

    @Schema(description = "Idade atual da criança em anos", example = "6")
    private Integer idadeAnos;

    @Schema(description = "Faixa etária da criança", example = "6-8 anos")
    private String faixaEtaria;

    @Schema(description = "Data e hora de criação do registro")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime criadaEm;

    @Schema(description = "Data e hora da última atualização")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime atualizadaEm;

    /**
     * Calcula a idade atual da criança em anos
     * 
     * @return idade em anos
     */
    public Integer getIdadeAnos() {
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
    public String getFaixaEtaria() {
        int idade = getIdadeAnos();
        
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
     * Verifica se a criança pode ler histórias da faixa etária especificada
     * 
     * @param faixaEtariaHistoria faixa etária da história
     * @return true se pode ler, false caso contrário
     */
    public boolean podeLerHistoriaDaFaixaEtaria(String faixaEtariaHistoria) {
        String faixaCrianca = getFaixaEtaria();
        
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
