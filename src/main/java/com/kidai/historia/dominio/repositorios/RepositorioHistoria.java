package com.kidai.historia.dominio.repositorios;

import com.kidai.historia.dominio.entidades.Historia;

import java.util.List;
import java.util.Optional;

/**
 * Interface do repositório de História seguindo os princípios da Clean Architecture
 * Define as operações de persistência sem depender de implementações específicas
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
public interface RepositorioHistoria {

    /**
     * Busca todas as histórias ativas ordenadas por data de criação
     * 
     * @return lista de histórias ativas
     */
    List<Historia> buscarTodasHistoriasAtivas();

    /**
     * Busca uma história pelo slug
     * 
     * @param slug slug da história
     * @return Optional contendo a história se encontrada
     */
    Optional<Historia> buscarPorSlug(String slug);

    /**
     * Busca uma história pelo ID
     * 
     * @param id ID da história
     * @return Optional contendo a história se encontrada
     */
    Optional<Historia> buscarPorId(String id);

    /**
     * Busca histórias por termo de busca
     * 
     * @param termoBusca termo para buscar no título, descrição ou autor
     * @return lista de histórias que correspondem ao termo
     */
    List<Historia> buscarPorTermoBusca(String termoBusca);

    /**
     * Busca histórias por faixa etária
     * 
     * @param faixaEtaria faixa etária das histórias
     * @return lista de histórias da faixa etária especificada
     */
    List<Historia> buscarPorFaixaEtaria(String faixaEtaria);

    /**
     * Busca histórias que possuem determinadas tags
     * 
     * @param tags lista de tags para filtrar
     * @return lista de histórias que possuem as tags
     */
    List<Historia> buscarPorTags(List<String> tags);

    /**
     * Busca histórias com filtros combinados
     * 
     * @param termoBusca termo de busca (opcional)
     * @param faixaEtaria faixa etária (opcional)
     * @param tags lista de tags (opcional)
     * @return lista de histórias filtradas
     */
    List<Historia> buscarComFiltros(String termoBusca, String faixaEtaria, List<String> tags);

    /**
     * Busca todas as tags únicas das histórias ativas
     * 
     * @return lista de tags únicas
     */
    List<String> buscarTodasTagsUnicas();

    /**
     * Busca todas as faixas etárias únicas das histórias ativas
     * 
     * @return lista de faixas etárias únicas
     */
    List<String> buscarTodasFaixasEtariasUnicas();

    /**
     * Salva uma história
     * 
     * @param historia história a ser salva
     * @return história salva
     */
    Historia salvar(Historia historia);

    /**
     * Atualiza uma história
     * 
     * @param historia história a ser atualizada
     * @return história atualizada
     */
    Historia atualizar(Historia historia);

    /**
     * Remove uma história (soft delete - marca como inativa)
     * 
     * @param id ID da história a ser removida
     */
    void remover(String id);

    /**
     * Remove uma história permanentemente
     * 
     * @param id ID da história a ser removida permanentemente
     */
    void removerPermanentemente(String id);

    /**
     * Verifica se existe uma história com o slug especificado
     * 
     * @param slug slug para verificar
     * @return true se existe, false caso contrário
     */
    boolean existePorSlug(String slug);

    /**
     * Conta o total de histórias ativas
     * 
     * @return número total de histórias ativas
     */
    long contarHistoriasAtivas();
}
