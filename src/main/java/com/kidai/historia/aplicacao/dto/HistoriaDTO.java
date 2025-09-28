package com.kidai.historia.aplicacao.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO para transferência de dados de História
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dados de uma história infantil")
public class HistoriaDTO {

    @Schema(description = "Identificador único da história", example = "hist-001")
    private String id;

    @Schema(description = "Slug único da história para URLs", example = "a-pequena-sereia")
    @NotBlank(message = "O slug da história é obrigatório")
    @Size(max = 191, message = "O slug deve ter no máximo 191 caracteres")
    private String slug;

    @Schema(description = "Título da história", example = "A Pequena Sereia")
    @NotBlank(message = "O título da história é obrigatório")
    @Size(max = 255, message = "O título deve ter no máximo 255 caracteres")
    private String titulo;

    @Schema(description = "Nome do autor da história", example = "Hans Christian Andersen")
    @NotBlank(message = "O autor da história é obrigatório")
    @Size(max = 255, message = "O nome do autor deve ter no máximo 255 caracteres")
    private String autor;

    @Schema(description = "URL da imagem de capa", example = "https://exemplo.com/capa.jpg")
    @NotBlank(message = "A imagem de capa é obrigatória")
    private String imagemCapa;

    @Schema(description = "Lição moral da história", example = "A importância da coragem e determinação")
    @NotBlank(message = "A lição da história é obrigatória")
    private String licao;

    @Schema(description = "Faixa etária recomendada", example = "6-8 anos")
    @NotBlank(message = "A faixa etária é obrigatória")
    private String faixaEtaria;

    @Schema(description = "Descrição detalhada da história")
    @NotBlank(message = "A descrição da história é obrigatória")
    private String descricao;

    @Schema(description = "Lista de páginas da história")
    @NotEmpty(message = "A história deve ter pelo menos uma página")
    private List<String> paginas;

    @Schema(description = "Tags da história", example = "[\"aventura\", \"coragem\", \"mar\"]")
    @NotEmpty(message = "A história deve ter pelo menos uma tag")
    private List<String> tags;

    @Schema(description = "Indica se a história está ativa", example = "true")
    private Boolean ativa;

    @Schema(description = "Data e hora de criação da história")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime criadaEm;

    @Schema(description = "Data e hora da última atualização")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime atualizadaEm;
}
