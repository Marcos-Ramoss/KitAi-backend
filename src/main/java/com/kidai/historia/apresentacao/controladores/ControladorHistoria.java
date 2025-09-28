package com.kidai.historia.apresentacao.controladores;

import com.kidai.historia.aplicacao.casos_uso.BuscarHistoriaPorSlugUseCase;
import com.kidai.historia.aplicacao.casos_uso.BuscarHistoriasComFiltrosUseCase;
import com.kidai.historia.aplicacao.casos_uso.BuscarTodasHistoriasUseCase;
import com.kidai.historia.aplicacao.dto.BuscarHistoriasDTO;
import com.kidai.historia.aplicacao.dto.HistoriaDTO;
import com.kidai.historia.aplicacao.dto.ListaHistoriasDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para operações relacionadas às histórias infantis
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/historias")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Histórias", description = "Operações relacionadas às histórias infantis")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:4200"})
public class ControladorHistoria {

    private final BuscarTodasHistoriasUseCase buscarTodasHistoriasUseCase;
    private final BuscarHistoriasComFiltrosUseCase buscarHistoriasComFiltrosUseCase;
    private final BuscarHistoriaPorSlugUseCase buscarHistoriaPorSlugUseCase;

    /**
     * Busca todas as histórias ativas com metadados
     * 
     * @return ListaHistoriasDTO contendo lista de histórias com metadados
     */
    @GetMapping
    @Operation(summary = "Buscar todas as histórias", 
               description = "Retorna todas as histórias ativas com metadados para filtros")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Histórias encontradas com sucesso",
                    content = @Content(mediaType = "application/json", 
                                     schema = @Schema(implementation = ListaHistoriasDTO.class))),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ListaHistoriasDTO buscarTodasHistorias() {
        ListaHistoriasDTO resultado = buscarTodasHistoriasUseCase.executar();
        log.info("Busca de todas as histórias concluída com sucesso. {} histórias encontradas", 
                resultado.getTotalHistorias());
        return resultado;
    }

    /**
     * Busca histórias em destaque (primeiras 4)
     * 
     * @return Lista de histórias em destaque
     */
    @GetMapping("/destaque")
    @Operation(summary = "Buscar histórias em destaque", 
               description = "Retorna as 4 histórias mais recentes para exibição em destaque")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Histórias em destaque encontradas",
                    content = @Content(mediaType = "application/json", 
                                     schema = @Schema(implementation = HistoriaDTO.class))),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public List<HistoriaDTO> buscarHistoriasDestaque() {
        List<HistoriaDTO> resultado = buscarTodasHistoriasUseCase.executarBuscarHistoriasDestaque();
        log.info("Busca de histórias em destaque concluída. {} histórias encontradas", 
                resultado.size());
        return resultado;
    }

    /**
     * Busca metadados das histórias (tags e faixas etárias disponíveis)
     * 
     * @return ListaHistoriasDTO contendo metadados
     */
    @GetMapping("/metadados")
    @Operation(summary = "Buscar metadados das histórias", 
               description = "Retorna tags e faixas etárias disponíveis para filtros")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Metadados encontrados com sucesso",
                    content = @Content(mediaType = "application/json", 
                                     schema = @Schema(implementation = ListaHistoriasDTO.class))),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public ListaHistoriasDTO buscarMetadados() {
        ListaHistoriasDTO resultado = buscarTodasHistoriasUseCase.executarBuscarMetadados();
        log.info("Busca de metadados concluída. {} tags e {} faixas etárias encontradas", 
                resultado.getTagsDisponiveis().size(), 
                resultado.getFaixasEtariasDisponiveis().size());
        return resultado;
    }

    /**
     * Busca histórias com filtros aplicados
     * 
     * @param termoBusca termo de busca (opcional)
     * @param faixaEtaria faixa etária para filtrar (opcional)
     * @param tags lista de tags para filtrar (opcional)
     * @param ordenacao tipo de ordenação (opcional)
     * @param direcao direção da ordenação (opcional)
     * @return Lista de histórias filtradas
     */
    @GetMapping("/buscar")
    @Operation(summary = "Buscar histórias com filtros", 
               description = "Busca histórias aplicando filtros de termo, faixa etária e tags")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso",
                    content = @Content(mediaType = "application/json", 
                                     schema = @Schema(implementation = HistoriaDTO.class))),
        @ApiResponse(responseCode = "400", description = "Parâmetros de busca inválidos"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public List<HistoriaDTO> buscarHistoriasComFiltros(
            @Parameter(description = "Termo de busca para título, descrição ou autor")
            @RequestParam(required = false) String termoBusca,
            
            @Parameter(description = "Faixa etária para filtrar", example = "6-8 anos")
            @RequestParam(required = false) String faixaEtaria,
            
            @Parameter(description = "Lista de tags para filtrar")
            @RequestParam(required = false) List<String> tags,
            
            @Parameter(description = "Tipo de ordenação", example = "titulo")
            @RequestParam(defaultValue = "data_criacao") String ordenacao,
            
            @Parameter(description = "Direção da ordenação", example = "asc")
            @RequestParam(defaultValue = "desc") String direcao) {
        
        log.info("Recebida requisição de busca com filtros - termo: '{}', faixa: '{}', tags: {}", 
                termoBusca, faixaEtaria, tags);

        BuscarHistoriasDTO filtros = BuscarHistoriasDTO.builder()
                .termoBusca(termoBusca)
                .faixaEtaria(faixaEtaria)
                .tags(tags)
                .ordenacao(ordenacao)
                .direcao(direcao)
                .build();

        List<HistoriaDTO> resultado = buscarHistoriasComFiltrosUseCase.executar(filtros);
        log.info("Busca com filtros concluída. {} histórias encontradas", resultado.size());
        return resultado;
    }

    /**
     * Busca rápida por termo
     * 
     * @param termo termo para buscar
     * @return Lista de histórias encontradas
     */
    @GetMapping("/busca-rapida")
    @Operation(summary = "Busca rápida por termo", 
               description = "Realiza busca rápida por termo no título, descrição ou autor")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Busca realizada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Termo de busca inválido"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public List<HistoriaDTO> buscarRapido(
            @Parameter(description = "Termo de busca", required = true)
            @RequestParam String termo) {
        List<HistoriaDTO> resultado = buscarHistoriasComFiltrosUseCase.executarBuscaRapida(termo);
        log.info("Busca rápida concluída. {} histórias encontradas para o termo '{}'", 
                resultado.size(), termo);
        return resultado;
    }

    /**
     * Busca uma história específica por slug
     * 
     * @param slug slug da história
     * @return História encontrada
     */
    @GetMapping("/{slug}")
    @Operation(summary = "Buscar história por slug", 
               description = "Retorna uma história específica baseada no slug")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "História encontrada com sucesso",
                    content = @Content(mediaType = "application/json", 
                                     schema = @Schema(implementation = HistoriaDTO.class))),
        @ApiResponse(responseCode = "404", description = "História não encontrada"),
        @ApiResponse(responseCode = "400", description = "Slug inválido"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public HistoriaDTO buscarHistoriaPorSlug(
            @Parameter(description = "Slug único da história", required = true)
            @PathVariable String slug) {
        Optional<HistoriaDTO> resultado = buscarHistoriaPorSlugUseCase.executar(slug);
        if (resultado.isPresent()) {
            log.info("História encontrada com sucesso para o slug: '{}'", slug);
            return resultado.get();
        } else {
            log.warn("História não encontrada para o slug: '{}'", slug);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "História não encontrada");
        }
    }

    /**
     * Verifica se uma história existe pelo slug
     * 
     * @param slug slug da história
     * @return Boolean indicando se a história existe
     */
    @GetMapping("/{slug}/existe")
    @Operation(summary = "Verificar existência de história", 
               description = "Verifica se existe uma história ativa com o slug especificado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Verificação realizada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Slug inválido"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public Boolean verificarExistenciaHistoria(
            @Parameter(description = "Slug único da história", required = true)
            @PathVariable String slug) {
        boolean existe = buscarHistoriaPorSlugUseCase.executarVerificarExistencia(slug);
        log.info("Verificação de existência concluída para slug '{}': {}", slug, existe);
        return existe;
    }
}
