package com.kidai.historia.dominio.repositorios;

import com.kidai.historia.dominio.entidades.Usuario;

import java.util.List;
import java.util.Optional;

/**
 * Interface do repositório de Usuário seguindo os princípios da Clean Architecture
 * Define as operações de persistência sem depender de implementações específicas
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
public interface RepositorioUsuario {

    /**
     * Busca um usuário pelo email
     * 
     * @param email email do usuário
     * @return Optional contendo o usuário se encontrado
     */
    Optional<Usuario> buscarPorEmail(String email);

    /**
     * Busca um usuário pelo ID
     * 
     * @param id ID do usuário
     * @return Optional contendo o usuário se encontrado
     */
    Optional<Usuario> buscarPorId(String id);

    /**
     * Busca todos os usuários
     * 
     * @return lista de todos os usuários
     */
    List<Usuario> buscarTodos();

    /**
     * Busca usuários por papel
     * 
     * @param papel papel do usuário
     * @return lista de usuários com o papel especificado
     */
    List<Usuario> buscarPorPapel(Usuario.PapelUsuario papel);

    /**
     * Busca usuários administradores
     * 
     * @return lista de usuários administradores
     */
    List<Usuario> buscarAdministradores();

    /**
     * Busca usuários responsáveis
     * 
     * @return lista de usuários responsáveis
     */
    List<Usuario> buscarResponsaveis();

    /**
     * Salva um usuário
     * 
     * @param usuario usuário a ser salvo
     * @return usuário salvo
     */
    Usuario salvar(Usuario usuario);

    /**
     * Atualiza um usuário
     * 
     * @param usuario usuário a ser atualizado
     * @return usuário atualizado
     */
    Usuario atualizar(Usuario usuario);

    /**
     * Remove um usuário
     * 
     * @param id ID do usuário a ser removido
     */
    void remover(String id);

    /**
     * Verifica se existe um usuário com o email especificado
     * 
     * @param email email para verificar
     * @return true se existe, false caso contrário
     */
    boolean existePorEmail(String email);

    /**
     * Conta o total de usuários
     * 
     * @return número total de usuários
     */
    long contarUsuarios();

    /**
     * Conta usuários por papel
     * 
     * @param papel papel para contar
     * @return número de usuários com o papel especificado
     */
    long contarPorPapel(Usuario.PapelUsuario papel);
}
