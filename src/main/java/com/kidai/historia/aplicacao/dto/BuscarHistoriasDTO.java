package com.kidai.historia.aplicacao.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO para critérios de busca de histórias
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Critérios para busca de histórias")
public class BuscarHistoriasDTO {

    @Schema(description = "Termo de busca para título, descrição ou autor", example = "sereia")
    private String termoBusca;

    @Schema(description = "Faixa etária para filtrar", example = "6-8 anos")
    private String faixaEtaria;

    @Schema(description = "Lista de tags para filtrar", example = "[\"aventura\", \"coragem\"]")
    private List<String> tags;

    @Schema(description = "Ordenação dos resultados", example = "titulo", 
            allowableValues = {"titulo", "autor", "data_criacao"})
    @Builder.Default
    private String ordenacao = "data_criacao";

    @Schema(description = "Direção da ordenação", example = "asc", 
            allowableValues = {"asc", "desc"})
    @Builder.Default
    private String direcao = "desc";

    @Schema(description = "Número da página para paginação", example = "1")
    @Builder.Default
    private Integer pagina = 1;

    @Schema(description = "Tamanho da página para paginação", example = "10")
    @Builder.Default
    private Integer tamanhoPagina = 10;

    /**
     * Verifica se há critérios de busca definidos
     * 
     * @return true se há critérios, false caso contrário
     */
    public boolean temCriteriosBusca() {
        return (termoBusca != null && !termoBusca.trim().isEmpty()) ||
               (faixaEtaria != null && !faixaEtaria.trim().isEmpty()) ||
               (tags != null && !tags.isEmpty());
    }

    /**
     * Normaliza o termo de busca removendo espaços extras
     * 
     * @return termo de busca normalizado
     */
    public String getTermoBuscaNormalizado() {
        return termoBusca != null ? termoBusca.trim() : null;
    }
}
