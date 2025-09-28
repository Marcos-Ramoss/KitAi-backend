package com.kidai.historia.infraestrutura.repositorios;

import com.kidai.historia.dominio.entidades.Historia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Interface JPA para operações de banco de dados da entidade História
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Repository
public interface RepositorioHistoriaJPA extends JpaRepository<Historia, String> {

    /**
     * Busca todas as histórias ativas ordenadas por data de criação
     * 
     * @return lista de histórias ativas
     */
    List<Historia> findByAtivaIsTrueOrderByCriadaEmDesc();

    /**
     * Busca uma história ativa pelo slug
     * 
     * @param slug slug da história
     * @return Optional contendo a história se encontrada e ativa
     */
    Optional<Historia> findBySlugAndAtivaIsTrue(String slug);

    /**
     * Busca uma história ativa pelo ID
     * 
     * @param id ID da história
     * @return Optional contendo a história se encontrada e ativa
     */
    Optional<Historia> findByIdAndAtivaIsTrue(String id);

    /**
     * Busca histórias ativas por termo de busca no título, descrição ou autor
     * 
     * @param termoBusca termo para buscar
     * @return lista de histórias que correspondem ao termo
     */
    @Query("SELECT h FROM Historia h WHERE h.ativa = true AND " +
           "(LOWER(h.titulo) LIKE LOWER(CONCAT('%', :termoBusca, '%')) OR " +
           "LOWER(h.descricao) LIKE LOWER(CONCAT('%', :termoBusca, '%')) OR " +
           "LOWER(h.autor) LIKE LOWER(CONCAT('%', :termoBusca, '%'))) " +
           "ORDER BY h.criadaEm DESC")
    List<Historia> findByTermoBusca(@Param("termoBusca") String termoBusca);

    /**
     * Busca histórias ativas por faixa etária
     * 
     * @param faixaEtaria faixa etária das histórias
     * @return lista de histórias da faixa etária especificada
     */
    List<Historia> findByFaixaEtariaAndAtivaIsTrueOrderByCriadaEmDesc(String faixaEtaria);

    /**
     * Busca histórias ativas com filtros combinados
     * 
     * @param termoBusca termo de busca (opcional)
     * @param faixaEtaria faixa etária (opcional)
     * @return lista de histórias filtradas
     */
    @Query("SELECT h FROM Historia h WHERE h.ativa = true " +
           "AND (:termoBusca IS NULL OR :termoBusca = '' OR " +
           "LOWER(h.titulo) LIKE LOWER(CONCAT('%', :termoBusca, '%')) OR " +
           "LOWER(h.descricao) LIKE LOWER(CONCAT('%', :termoBusca, '%')) OR " +
           "LOWER(h.autor) LIKE LOWER(CONCAT('%', :termoBusca, '%'))) " +
           "AND (:faixaEtaria IS NULL OR :faixaEtaria = '' OR h.faixaEtaria = :faixaEtaria) " +
           "ORDER BY h.criadaEm DESC")
    List<Historia> findComFiltros(@Param("termoBusca") String termoBusca,
                                 @Param("faixaEtaria") String faixaEtaria);

    /**
     * Busca todas as tags únicas das histórias ativas
     * 
     * @return lista de tags únicas
     */
    @Query("SELECT DISTINCT tag FROM Historia h JOIN h.tags tag WHERE h.ativa = true ORDER BY tag")
    List<String> findAllTagsUnicas();

    /**
     * Busca todas as faixas etárias únicas das histórias ativas
     * 
     * @return lista de faixas etárias únicas
     */
    @Query("SELECT DISTINCT h.faixaEtaria FROM Historia h WHERE h.ativa = true ORDER BY h.faixaEtaria")
    List<String> findAllFaixasEtariasUnicas();

    /**
     * Verifica se existe uma história com o slug especificado
     * 
     * @param slug slug para verificar
     * @return true se existe, false caso contrário
     */
    boolean existsBySlug(String slug);

    /**
     * Verifica se existe uma história ativa com o slug especificado
     * 
     * @param slug slug para verificar
     * @return true se existe e está ativa, false caso contrário
     */
    boolean existsBySlugAndAtivaIsTrue(String slug);

    /**
     * Conta o total de histórias ativas
     * 
     * @return número total de histórias ativas
     */
    long countByAtivaIsTrue();

    /**
     * Busca histórias que possuem pelo menos uma das tags especificadas
     * 
     * @param tags lista de tags para buscar
     * @return lista de histórias que possuem as tags
     */
    @Query("SELECT DISTINCT h FROM Historia h JOIN h.tags t WHERE h.ativa = true AND t IN :tags ORDER BY h.criadaEm DESC")
    List<Historia> findByTagsIn(@Param("tags") List<String> tags);

    /**
     * Busca histórias por autor
     * 
     * @param autor nome do autor
     * @return lista de histórias do autor
     */
    List<Historia> findByAutorContainingIgnoreCaseAndAtivaIsTrueOrderByCriadaEmDesc(String autor);

    /**
     * Busca as N histórias mais recentes
     * 
     * @param limite número máximo de histórias
     * @return lista das histórias mais recentes
     */
    @Query("SELECT h FROM Historia h WHERE h.ativa = true ORDER BY h.criadaEm DESC LIMIT :limite")
    List<Historia> findTopNHistoriasRecentes(@Param("limite") int limite);
}
