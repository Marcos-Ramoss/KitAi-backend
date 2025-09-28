package com.kidai.historia.aplicacao.casos_uso;

import com.kidai.historia.aplicacao.dto.HistoriaDTO;
import com.kidai.historia.aplicacao.mappers.HistoriaMapper;
import com.kidai.historia.dominio.entidades.Historia;
import com.kidai.historia.dominio.repositorios.RepositorioHistoria;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Caso de uso para buscar uma história específica por slug
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class BuscarHistoriaPorSlugUseCase {

    private final RepositorioHistoria repositorioHistoria;
    private final HistoriaMapper historiaMapper;

    /**
     * Executa a busca de uma história por slug
     * 
     * @param slug slug da história
     * @return Optional contendo HistoriaDTO se encontrada
     */
    public Optional<HistoriaDTO> executar(String slug) {
        log.info("Iniciando busca de história por slug: '{}'", slug);
        
        try {
            validarSlug(slug);
            
            Optional<Historia> historiaOpt = repositorioHistoria.buscarPorSlug(slug);
            
            if (historiaOpt.isEmpty()) {
                log.warn("História não encontrada para o slug: '{}'", slug);
                return Optional.empty();
            }
            
            Historia historia = historiaOpt.get();
            
            // Verifica se a história está ativa
            if (!historia.estaAtiva()) {
                log.warn("História encontrada mas está inativa para o slug: '{}'", slug);
                return Optional.empty();
            }
            
            HistoriaDTO resultado = historiaMapper.paraDTO(historia);
            
            log.info("História encontrada com sucesso para o slug: '{}' - Título: '{}'", 
                    slug, historia.getTitulo());
            return Optional.of(resultado);
            
        } catch (IllegalArgumentException e) {
            log.warn("Erro de validação no slug: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Erro ao buscar história por slug: '{}'", slug, e);
            throw new RuntimeException("Erro interno ao buscar história por slug", e);
        }
    }

    /**
     * Executa a busca de uma história por slug retornando apenas dados básicos
     * 
     * @param slug slug da história
     * @return Optional contendo HistoriaDTO resumido se encontrada
     */
    public Optional<HistoriaDTO> executarBuscarResumo(String slug) {
        log.info("Iniciando busca de resumo da história por slug: '{}'", slug);
        
        try {
            validarSlug(slug);
            
            Optional<Historia> historiaOpt = repositorioHistoria.buscarPorSlug(slug);
            
            if (historiaOpt.isEmpty()) {
                log.warn("História não encontrada para o slug: '{}'", slug);
                return Optional.empty();
            }
            
            Historia historia = historiaOpt.get();
            
            if (!historia.estaAtiva()) {
                log.warn("História encontrada mas está inativa para o slug: '{}'", slug);
                return Optional.empty();
            }
            
            HistoriaDTO resultado = historiaMapper.paraDTOResumido(historia);
            
            log.info("Resumo da história encontrado com sucesso para o slug: '{}'", slug);
            return Optional.of(resultado);
            
        } catch (IllegalArgumentException e) {
            log.warn("Erro de validação no slug: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Erro ao buscar resumo da história por slug: '{}'", slug, e);
            throw new RuntimeException("Erro interno ao buscar resumo da história", e);
        }
    }

    /**
     * Verifica se existe uma história com o slug especificado
     * 
     * @param slug slug para verificar
     * @return true se existe e está ativa, false caso contrário
     */
    public boolean executarVerificarExistencia(String slug) {
        log.info("Verificando existência de história com slug: '{}'", slug);
        
        try {
            validarSlug(slug);
            
            Optional<Historia> historiaOpt = repositorioHistoria.buscarPorSlug(slug);
            
            boolean existe = historiaOpt.isPresent() && historiaOpt.get().estaAtiva();
            
            log.info("Verificação de existência concluída para slug '{}': {}", slug, existe);
            return existe;
            
        } catch (IllegalArgumentException e) {
            log.warn("Erro de validação no slug: {}", e.getMessage());
            return false;
        } catch (Exception e) {
            log.error("Erro ao verificar existência da história por slug: '{}'", slug, e);
            return false;
        }
    }

    /**
     * Busca uma história por ID (método auxiliar)
     * 
     * @param id ID da história
     * @return Optional contendo HistoriaDTO se encontrada
     */
    public Optional<HistoriaDTO> executarBuscarPorId(String id) {
        log.info("Iniciando busca de história por ID: '{}'", id);
        
        try {
            if (id == null || id.trim().isEmpty()) {
                throw new IllegalArgumentException("ID da história não pode ser vazio");
            }
            
            Optional<Historia> historiaOpt = repositorioHistoria.buscarPorId(id);
            
            if (historiaOpt.isEmpty()) {
                log.warn("História não encontrada para o ID: '{}'", id);
                return Optional.empty();
            }
            
            Historia historia = historiaOpt.get();
            
            if (!historia.estaAtiva()) {
                log.warn("História encontrada mas está inativa para o ID: '{}'", id);
                return Optional.empty();
            }
            
            HistoriaDTO resultado = historiaMapper.paraDTO(historia);
            
            log.info("História encontrada com sucesso para o ID: '{}' - Título: '{}'", 
                    id, historia.getTitulo());
            return Optional.of(resultado);
            
        } catch (IllegalArgumentException e) {
            log.warn("Erro de validação no ID: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Erro ao buscar história por ID: '{}'", id, e);
            throw new RuntimeException("Erro interno ao buscar história por ID", e);
        }
    }

    /**
     * Valida o slug fornecido
     * 
     * @param slug slug para validar
     */
    private void validarSlug(String slug) {
        if (slug == null || slug.trim().isEmpty()) {
            throw new IllegalArgumentException("Slug da história não pode ser vazio");
        }
        
        if (slug.length() > 191) {
            throw new IllegalArgumentException("Slug da história não pode ter mais de 191 caracteres");
        }
        
        // Validação básica de formato de slug
        if (!slug.matches("^[a-z0-9-]+$")) {
            throw new IllegalArgumentException("Slug deve conter apenas letras minúsculas, números e hífens");
        }
    }
}
