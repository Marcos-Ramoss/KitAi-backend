package com.kidai.historia.aplicacao.casos_uso;

import com.kidai.historia.aplicacao.dto.BuscarHistoriasDTO;
import com.kidai.historia.aplicacao.dto.HistoriaDTO;
import com.kidai.historia.aplicacao.mappers.HistoriaMapper;
import com.kidai.historia.dominio.entidades.Historia;
import com.kidai.historia.dominio.repositorios.RepositorioHistoria;
import com.kidai.historia.dominio.servicos.ServicoHistoriaDominio;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Caso de uso para buscar histórias com filtros
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class BuscarHistoriasComFiltrosUseCase {

    private final RepositorioHistoria repositorioHistoria;
    private final HistoriaMapper historiaMapper;
    private final ServicoHistoriaDominio servicoHistoriaDominio;

    /**
     * Executa a busca de histórias com filtros aplicados
     * 
     * @param filtros critérios de busca
     * @return Lista de HistoriaDTO filtradas
     */
    public List<HistoriaDTO> executar(BuscarHistoriasDTO filtros) {
        log.info("Iniciando busca de histórias com filtros: {}", filtros);
        
        try {
            validarFiltros(filtros);
            
            List<Historia> historias;
            
            // Se não há critérios específicos, busca todas
            if (!filtros.temCriteriosBusca()) {
                historias = repositorioHistoria.buscarTodasHistoriasAtivas();
                log.debug("Nenhum filtro específico aplicado, buscando todas as histórias");
            } else {
                // Aplica filtros específicos
                historias = repositorioHistoria.buscarComFiltros(
                        filtros.getTermoBuscaNormalizado(),
                        filtros.getFaixaEtaria(),
                        filtros.getTags()
                );
                log.debug("Filtros aplicados: termo='{}', faixaEtaria='{}', tags='{}'", 
                        filtros.getTermoBuscaNormalizado(), filtros.getFaixaEtaria(), filtros.getTags());
            }
            
            // Aplica ordenação
            List<Historia> historiasOrdenadas = aplicarOrdenacao(historias, filtros);
            
            // Converte para DTO
            List<HistoriaDTO> resultado = historiaMapper.paraDTOList(historiasOrdenadas);
            
            log.info("Busca com filtros concluída. {} histórias encontradas", resultado.size());
            return resultado;
            
        } catch (IllegalArgumentException e) {
            log.warn("Erro de validação nos filtros: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Erro ao buscar histórias com filtros", e);
            throw new RuntimeException("Erro interno ao buscar histórias com filtros", e);
        }
    }

    /**
     * Executa busca rápida por termo (sem outros filtros)
     * 
     * @param termoBusca termo para buscar
     * @return Lista de HistoriaDTO encontradas
     */
    public List<HistoriaDTO> executarBuscaRapida(String termoBusca) {
        log.info("Iniciando busca rápida por termo: '{}'", termoBusca);
        
        if (termoBusca == null || termoBusca.trim().isEmpty()) {
            log.warn("Termo de busca vazio, retornando lista vazia");
            return List.of();
        }
        
        try {
            List<Historia> historias = repositorioHistoria.buscarPorTermoBusca(termoBusca.trim());
            List<Historia> historiasOrdenadas = servicoHistoriaDominio.ordenarPorDataCriacao(historias);
            List<HistoriaDTO> resultado = historiaMapper.paraDTOList(historiasOrdenadas);
            
            log.info("Busca rápida concluída. {} histórias encontradas para o termo '{}'", 
                    resultado.size(), termoBusca);
            return resultado;
            
        } catch (Exception e) {
            log.error("Erro na busca rápida por termo: '{}'", termoBusca, e);
            throw new RuntimeException("Erro interno na busca rápida", e);
        }
    }

    /**
     * Busca histórias por faixa etária específica
     * 
     * @param faixaEtaria faixa etária para filtrar
     * @return Lista de HistoriaDTO da faixa etária
     */
    public List<HistoriaDTO> executarBuscaPorFaixaEtaria(String faixaEtaria) {
        log.info("Iniciando busca por faixa etária: '{}'", faixaEtaria);
        
        if (faixaEtaria == null || faixaEtaria.trim().isEmpty()) {
            log.warn("Faixa etária vazia, retornando lista vazia");
            return List.of();
        }
        
        try {
            List<Historia> historias = repositorioHistoria.buscarPorFaixaEtaria(faixaEtaria);
            List<Historia> historiasOrdenadas = servicoHistoriaDominio.ordenarPorDataCriacao(historias);
            List<HistoriaDTO> resultado = historiaMapper.paraDTOList(historiasOrdenadas);
            
            log.info("Busca por faixa etária concluída. {} histórias encontradas para '{}'", 
                    resultado.size(), faixaEtaria);
            return resultado;
            
        } catch (Exception e) {
            log.error("Erro na busca por faixa etária: '{}'", faixaEtaria, e);
            throw new RuntimeException("Erro interno na busca por faixa etária", e);
        }
    }

    /**
     * Busca histórias por tags específicas
     * 
     * @param tags lista de tags para filtrar
     * @return Lista de HistoriaDTO com as tags
     */
    public List<HistoriaDTO> executarBuscaPorTags(List<String> tags) {
        log.info("Iniciando busca por tags: {}", tags);
        
        if (tags == null || tags.isEmpty()) {
            log.warn("Lista de tags vazia, retornando lista vazia");
            return List.of();
        }
        
        try {
            List<Historia> historias = repositorioHistoria.buscarPorTags(tags);
            List<Historia> historiasOrdenadas = servicoHistoriaDominio.ordenarPorDataCriacao(historias);
            List<HistoriaDTO> resultado = historiaMapper.paraDTOList(historiasOrdenadas);
            
            log.info("Busca por tags concluída. {} histórias encontradas para tags: {}", 
                    resultado.size(), tags);
            return resultado;
            
        } catch (Exception e) {
            log.error("Erro na busca por tags: {}", tags, e);
            throw new RuntimeException("Erro interno na busca por tags", e);
        }
    }

    /**
     * Valida os filtros de busca
     * 
     * @param filtros filtros para validar
     */
    private void validarFiltros(BuscarHistoriasDTO filtros) {
        if (filtros == null) {
            throw new IllegalArgumentException("Filtros de busca não podem ser nulos");
        }
        
        if (filtros.getPagina() != null && filtros.getPagina() < 1) {
            throw new IllegalArgumentException("Número da página deve ser maior que zero");
        }
        
        if (filtros.getTamanhoPagina() != null && filtros.getTamanhoPagina() < 1) {
            throw new IllegalArgumentException("Tamanho da página deve ser maior que zero");
        }
        
        if (filtros.getTamanhoPagina() != null && filtros.getTamanhoPagina() > 100) {
            throw new IllegalArgumentException("Tamanho da página não pode ser maior que 100");
        }
    }

    /**
     * Aplica ordenação baseada nos critérios especificados
     * 
     * @param historias lista de histórias para ordenar
     * @param filtros filtros contendo critérios de ordenação
     * @return lista de histórias ordenadas
     */
    private List<Historia> aplicarOrdenacao(List<Historia> historias, BuscarHistoriasDTO filtros) {
        String ordenacao = filtros.getOrdenacao();
        
        return switch (ordenacao.toLowerCase()) {
            case "titulo" -> servicoHistoriaDominio.ordenarPorTitulo(historias);
            case "autor" -> servicoHistoriaDominio.ordenarPorAutor(historias);
            case "data_criacao" -> servicoHistoriaDominio.ordenarPorDataCriacao(historias);
            default -> {
                log.warn("Ordenação '{}' não reconhecida, usando ordenação padrão por data", ordenacao);
                yield servicoHistoriaDominio.ordenarPorDataCriacao(historias);
            }
        };
    }
}
