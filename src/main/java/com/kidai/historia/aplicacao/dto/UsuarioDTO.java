package com.kidai.historia.aplicacao.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO para transferência de dados de Usuário
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dados de um usuário do sistema")
public class UsuarioDTO {

    @Schema(description = "Identificador único do usuário", example = "user-001")
    private String id;

    @Schema(description = "Email do usuário", example = "joao@exemplo.com")
    @NotBlank(message = "O email é obrigatório")
    @Email(message = "O email deve ter um formato válido")
    @Size(max = 191, message = "O email deve ter no máximo 191 caracteres")
    private String email;

    @Schema(description = "Nome completo do usuário", example = "João Silva")
    @Size(max = 255, message = "O nome deve ter no máximo 255 caracteres")
    private String nome;

    @Schema(description = "Papel do usuário no sistema", example = "RESPONSAVEL", 
            allowableValues = {"ADMINISTRADOR", "RESPONSAVEL"})
    private String papel;

    @Schema(description = "Lista de crianças vinculadas ao usuário")
    private List<CriancaDTO> criancas;

    @Schema(description = "Data e hora de criação do usuário")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime criadoEm;

    @Schema(description = "Data e hora da última atualização")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime atualizadoEm;

    /**
     * Verifica se o usuário é administrador
     * 
     * @return true se é administrador, false caso contrário
     */
    public boolean ehAdministrador() {
        return "ADMINISTRADOR".equals(papel);
    }

    /**
     * Verifica se o usuário é responsável
     * 
     * @return true se é responsável, false caso contrário
     */
    public boolean ehResponsavel() {
        return "RESPONSAVEL".equals(papel);
    }

    /**
     * Obtém o número de crianças vinculadas
     * 
     * @return número de crianças
     */
    public int getQuantidadeCriancas() {
        return criancas != null ? criancas.size() : 0;
    }
}
