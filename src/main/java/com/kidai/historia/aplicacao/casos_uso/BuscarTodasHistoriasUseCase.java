package com.kidai.historia.aplicacao.casos_uso;

import com.kidai.historia.aplicacao.dto.HistoriaDTO;
import com.kidai.historia.aplicacao.dto.ListaHistoriasDTO;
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
 * Caso de uso para buscar todas as histórias ativas
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class BuscarTodasHistoriasUseCase {

    private final RepositorioHistoria repositorioHistoria;
    private final HistoriaMapper historiaMapper;
    private final ServicoHistoriaDominio servicoHistoriaDominio;

    /**
     * Executa a busca de todas as histórias ativas com metadados
     * 
     * @return ListaHistoriasDTO com histórias e metadados
     */
    public ListaHistoriasDTO executar() {
        log.info("Iniciando busca de todas as histórias ativas");
        
        try {
            // Busca todas as histórias ativas
            List<Historia> historias = repositorioHistoria.buscarTodasHistoriasAtivas();
            log.debug("Encontradas {} histórias ativas", historias.size());
            
            // Ordena por data de criação (mais recentes primeiro)
            List<Historia> historiasOrdenadas = servicoHistoriaDominio.ordenarPorDataCriacao(historias);
            
            // Converte para DTO
            List<HistoriaDTO> historiasDTO = historiaMapper.paraDTOList(historiasOrdenadas);
            
            // Extrai metadados para filtros
            List<String> tagsDisponiveis = servicoHistoriaDominio.extrairTagsUnicas(historias);
            List<String> faixasEtariasDisponiveis = servicoHistoriaDominio.extrairFaixasEtariasUnicas(historias);
            
            // Monta resposta
            ListaHistoriasDTO resultado = ListaHistoriasDTO.builder()
                    .historias(historiasDTO)
                    .totalHistorias((long) historias.size())
                    .tagsDisponiveis(tagsDisponiveis)
                    .faixasEtariasDisponiveis(faixasEtariasDisponiveis)
                    .paginaAtual(1)
                    .tamanhoPagina(historiasDTO.size())
                    .build();
            
            log.info("Busca concluída com sucesso. {} histórias encontradas", historias.size());
            return resultado;
            
        } catch (Exception e) {
            log.error("Erro ao buscar todas as histórias", e);
            throw new RuntimeException("Erro interno ao buscar histórias", e);
        }
    }

    /**
     * Executa a busca de histórias em destaque (primeiras 4)
     * 
     * @return Lista de HistoriaDTO em destaque
     */
    public List<HistoriaDTO> executarBuscarHistoriasDestaque() {
        log.info("Iniciando busca de histórias em destaque");
        
        try {
            List<Historia> todasHistorias = repositorioHistoria.buscarTodasHistoriasAtivas();
            List<Historia> historiasOrdenadas = servicoHistoriaDominio.ordenarPorDataCriacao(todasHistorias);
            
            // Pega apenas as 4 primeiras
            List<Historia> historiasDestaque = historiasOrdenadas.stream()
                    .limit(4)
                    .toList();
            
            List<HistoriaDTO> resultado = historiaMapper.paraDTOList(historiasDestaque);
            
            log.info("Busca de histórias em destaque concluída. {} histórias encontradas", resultado.size());
            return resultado;
            
        } catch (Exception e) {
            log.error("Erro ao buscar histórias em destaque", e);
            throw new RuntimeException("Erro interno ao buscar histórias em destaque", e);
        }
    }

    /**
     * Busca metadados das histórias (tags e faixas etárias disponíveis)
     * 
     * @return ListaHistoriasDTO apenas com metadados
     */
    public ListaHistoriasDTO executarBuscarMetadados() {
        log.info("Iniciando busca de metadados das histórias");
        
        try {
            List<Historia> historias = repositorioHistoria.buscarTodasHistoriasAtivas();
            
            List<String> tagsDisponiveis = servicoHistoriaDominio.extrairTagsUnicas(historias);
            List<String> faixasEtariasDisponiveis = servicoHistoriaDominio.extrairFaixasEtariasUnicas(historias);
            
            ListaHistoriasDTO resultado = ListaHistoriasDTO.builder()
                    .tagsDisponiveis(tagsDisponiveis)
                    .faixasEtariasDisponiveis(faixasEtariasDisponiveis)
                    .totalHistorias((long) historias.size())
                    .build();
            
            log.info("Busca de metadados concluída. {} tags e {} faixas etárias encontradas", 
                    tagsDisponiveis.size(), faixasEtariasDisponiveis.size());
            return resultado;
            
        } catch (Exception e) {
            log.error("Erro ao buscar metadados das histórias", e);
            throw new RuntimeException("Erro interno ao buscar metadados", e);
        }
    }
}
