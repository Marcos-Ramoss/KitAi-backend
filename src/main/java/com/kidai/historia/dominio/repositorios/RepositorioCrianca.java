package com.kidai.historia.dominio.repositorios;

import com.kidai.historia.dominio.entidades.Crianca;

import java.util.List;
import java.util.Optional;

/**
 * Interface do repositório de Criança seguindo os princípios da Clean Architecture
 * Define as operações de persistência sem depender de implementações específicas
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
public interface RepositorioCrianca {

    /**
     * Busca uma criança pelo ID
     * 
     * @param id ID da criança
     * @return Optional contendo a criança se encontrada
     */
    Optional<Crianca> buscarPorId(String id);

    /**
     * Busca todas as crianças de um usuário
     * 
     * @param usuarioId ID do usuário responsável
     * @return lista de crianças do usuário
     */
    List<Crianca> buscarPorUsuarioId(String usuarioId);

    /**
     * Busca crianças por faixa etária
     * 
     * @param faixaEtaria faixa etária das crianças
     * @return lista de crianças na faixa etária especificada
     */
    List<Crianca> buscarPorFaixaEtaria(String faixaEtaria);

    /**
     * Busca crianças por nome (busca parcial)
     * 
     * @param nome nome ou parte do nome da criança
     * @return lista de crianças com o nome correspondente
     */
    List<Crianca> buscarPorNome(String nome);

    /**
     * Busca todas as crianças
     * 
     * @return lista de todas as crianças
     */
    List<Crianca> buscarTodas();

    /**
     * Salva uma criança
     * 
     * @param crianca criança a ser salva
     * @return criança salva
     */
    Crianca salvar(Crianca crianca);

    /**
     * Atualiza uma criança
     * 
     * @param crianca criança a ser atualizada
     * @return criança atualizada
     */
    Crianca atualizar(Crianca crianca);

    /**
     * Remove uma criança
     * 
     * @param id ID da criança a ser removida
     */
    void remover(String id);

    /**
     * Conta o total de crianças
     * 
     * @return número total de crianças
     */
    long contarCriancas();

    /**
     * Conta crianças de um usuário específico
     * 
     * @param usuarioId ID do usuário
     * @return número de crianças do usuário
     */
    long contarPorUsuario(String usuarioId);

    /**
     * Conta crianças por faixa etária
     * 
     * @param faixaEtaria faixa etária para contar
     * @return número de crianças na faixa etária
     */
    long contarPorFaixaEtaria(String faixaEtaria);
}
