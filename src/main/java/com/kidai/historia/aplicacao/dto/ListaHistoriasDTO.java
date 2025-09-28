package com.kidai.historia.aplicacao.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO para resposta de lista de histórias com metadados
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Lista de histórias com metadados para filtros")
public class ListaHistoriasDTO {

    @Schema(description = "Lista de histórias")
    private List<HistoriaDTO> historias;

    @Schema(description = "Total de histórias encontradas", example = "25")
    private Long totalHistorias;

    @Schema(description = "Tags disponíveis para filtro", example = "[\"aventura\", \"coragem\", \"amizade\"]")
    private List<String> tagsDisponiveis;

    @Schema(description = "Faixas etárias disponíveis", example = "[\"3-5 anos\", \"6-8 anos\"]")
    private List<String> faixasEtariasDisponiveis;

    @Schema(description = "Número da página atual", example = "1")
    private Integer paginaAtual;

    @Schema(description = "Tamanho da página", example = "10")
    private Integer tamanhoPagina;

    @Schema(description = "Total de páginas", example = "3")
    private Integer totalPaginas;

    @Schema(description = "Indica se há próxima página", example = "true")
    private Boolean temProximaPagina;

    @Schema(description = "Indica se há página anterior", example = "false")
    private Boolean temPaginaAnterior;

    /**
     * Calcula se tem próxima página
     * 
     * @return true se tem próxima página, false caso contrário
     */
    public Boolean getTemProximaPagina() {
        if (paginaAtual == null || totalPaginas == null) {
            return false;
        }
        return paginaAtual < totalPaginas;
    }

    /**
     * Calcula se tem página anterior
     * 
     * @return true se tem página anterior, false caso contrário
     */
    public Boolean getTemPaginaAnterior() {
        if (paginaAtual == null) {
            return false;
        }
        return paginaAtual > 1;
    }

    /**
     * Calcula o total de páginas baseado no total de histórias e tamanho da página
     * 
     * @return total de páginas
     */
    public Integer getTotalPaginas() {
        if (totalHistorias == null || tamanhoPagina == null || tamanhoPagina == 0) {
            return 0;
        }
        return (int) Math.ceil((double) totalHistorias / tamanhoPagina);
    }
}
