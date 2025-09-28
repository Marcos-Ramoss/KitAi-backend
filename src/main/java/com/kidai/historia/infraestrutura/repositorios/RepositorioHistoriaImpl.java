package com.kidai.historia.infraestrutura.repositorios;

import com.kidai.historia.dominio.entidades.Historia;
import com.kidai.historia.dominio.repositorios.RepositorioHistoria;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Implementação concreta do repositório de História usando JPA
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Repository
@RequiredArgsConstructor
@Slf4j
public class RepositorioHistoriaImpl implements RepositorioHistoria {

    private final RepositorioHistoriaJPA repositorioJPA;

    @Override
    public List<Historia> buscarTodasHistoriasAtivas() {
        log.debug("Buscando todas as histórias ativas");
        return repositorioJPA.findByAtivaIsTrueOrderByCriadaEmDesc();
    }

    @Override
    public Optional<Historia> buscarPorSlug(String slug) {
        log.debug("Buscando história por slug: {}", slug);
        return repositorioJPA.findBySlugAndAtivaIsTrue(slug);
    }

    @Override
    public Optional<Historia> buscarPorId(String id) {
        log.debug("Buscando história por ID: {}", id);
        return repositorioJPA.findByIdAndAtivaIsTrue(id);
    }

    @Override
    public List<Historia> buscarPorTermoBusca(String termoBusca) {
        log.debug("Buscando histórias por termo: {}", termoBusca);
        if (termoBusca == null || termoBusca.trim().isEmpty()) {
            return buscarTodasHistoriasAtivas();
        }
        return repositorioJPA.findByTermoBusca(termoBusca.trim());
    }

    @Override
    public List<Historia> buscarPorFaixaEtaria(String faixaEtaria) {
        log.debug("Buscando histórias por faixa etária: {}", faixaEtaria);
        if (faixaEtaria == null || faixaEtaria.trim().isEmpty()) {
            return buscarTodasHistoriasAtivas();
        }
        return repositorioJPA.findByFaixaEtariaAndAtivaIsTrueOrderByCriadaEmDesc(faixaEtaria);
    }

    @Override
    public List<Historia> buscarPorTags(List<String> tags) {
        log.debug("Buscando histórias por tags: {}", tags);
        if (tags == null || tags.isEmpty()) {
            return buscarTodasHistoriasAtivas();
        }
        return repositorioJPA.findByTagsIn(tags);
    }

    @Override
    public List<Historia> buscarComFiltros(String termoBusca, String faixaEtaria, List<String> tags) {
        log.debug("Buscando histórias com filtros - termo: {}, faixa: {}, tags: {}", 
                termoBusca, faixaEtaria, tags);
        
        // Se há tags específicas, usa busca por tags e depois filtra
        if (tags != null && !tags.isEmpty()) {
            List<Historia> historiasPorTags = repositorioJPA.findByTagsIn(tags);
            
            // Aplica filtros adicionais em memória se necessário
            return historiasPorTags.stream()
                    .filter(h -> termoBusca == null || termoBusca.trim().isEmpty() || 
                               h.correspondeAoTermoBusca(termoBusca))
                    .filter(h -> faixaEtaria == null || faixaEtaria.trim().isEmpty() || 
                               h.correspondeAFaixaEtaria(faixaEtaria))
                    .toList();
        }
        
        // Caso contrário, usa query otimizada
        return repositorioJPA.findComFiltros(termoBusca, faixaEtaria);
    }

    @Override
    public List<String> buscarTodasTagsUnicas() {
        log.debug("Buscando todas as tags únicas");
        return repositorioJPA.findAllTagsUnicas();
    }

    @Override
    public List<String> buscarTodasFaixasEtariasUnicas() {
        log.debug("Buscando todas as faixas etárias únicas");
        return repositorioJPA.findAllFaixasEtariasUnicas();
    }

    @Override
    public Historia salvar(Historia historia) {
        log.debug("Salvando história: {}", historia.getTitulo());
        try {
            Historia historiaSalva = repositorioJPA.save(historia);
            log.info("História salva com sucesso - ID: {}, Título: {}", 
                    historiaSalva.getId(), historiaSalva.getTitulo());
            return historiaSalva;
        } catch (Exception e) {
            log.error("Erro ao salvar história: {}", historia.getTitulo(), e);
            throw new RuntimeException("Erro ao salvar história", e);
        }
    }

    @Override
    public Historia atualizar(Historia historia) {
        log.debug("Atualizando história: {}", historia.getTitulo());
        try {
            if (!repositorioJPA.existsById(historia.getId())) {
                throw new RuntimeException("História não encontrada para atualização: " + historia.getId());
            }
            
            Historia historiaAtualizada = repositorioJPA.save(historia);
            log.info("História atualizada com sucesso - ID: {}, Título: {}", 
                    historiaAtualizada.getId(), historiaAtualizada.getTitulo());
            return historiaAtualizada;
        } catch (Exception e) {
            log.error("Erro ao atualizar história: {}", historia.getTitulo(), e);
            throw new RuntimeException("Erro ao atualizar história", e);
        }
    }

    @Override
    public void remover(String id) {
        log.debug("Removendo história (soft delete): {}", id);
        try {
            Optional<Historia> historiaOpt = repositorioJPA.findById(id);
            if (historiaOpt.isPresent()) {
                Historia historia = historiaOpt.get();
                historia.desativar();
                repositorioJPA.save(historia);
                log.info("História desativada com sucesso - ID: {}", id);
            } else {
                log.warn("História não encontrada para remoção: {}", id);
                throw new RuntimeException("História não encontrada: " + id);
            }
        } catch (Exception e) {
            log.error("Erro ao remover história: {}", id, e);
            throw new RuntimeException("Erro ao remover história", e);
        }
    }

    @Override
    public void removerPermanentemente(String id) {
        log.debug("Removendo história permanentemente: {}", id);
        try {
            if (repositorioJPA.existsById(id)) {
                repositorioJPA.deleteById(id);
                log.info("História removida permanentemente - ID: {}", id);
            } else {
                log.warn("História não encontrada para remoção permanente: {}", id);
                throw new RuntimeException("História não encontrada: " + id);
            }
        } catch (Exception e) {
            log.error("Erro ao remover história permanentemente: {}", id, e);
            throw new RuntimeException("Erro ao remover história permanentemente", e);
        }
    }

    @Override
    public boolean existePorSlug(String slug) {
        log.debug("Verificando existência por slug: {}", slug);
        return repositorioJPA.existsBySlugAndAtivaIsTrue(slug);
    }

    @Override
    public long contarHistoriasAtivas() {
        log.debug("Contando histórias ativas");
        return repositorioJPA.countByAtivaIsTrue();
    }
}
