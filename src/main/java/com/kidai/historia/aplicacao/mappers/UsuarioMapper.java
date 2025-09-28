package com.kidai.historia.aplicacao.mappers;

import com.kidai.historia.aplicacao.dto.UsuarioDTO;
import com.kidai.historia.dominio.entidades.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper manual para conversão entre Usuario e UsuarioDTO
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Component
@RequiredArgsConstructor
public class UsuarioMapper {

    private final CriancaMapper criancaMapper;

    /**
     * Converte uma entidade Usuario para UsuarioDTO
     * 
     * @param usuario entidade Usuario
     * @return UsuarioDTO correspondente
     */
    public UsuarioDTO paraDTO(Usuario usuario) {
        if (usuario == null) {
            return null;
        }

        return UsuarioDTO.builder()
                .id(usuario.getId())
                .email(usuario.getEmail())
                .nome(usuario.getNome())
                .papel(usuario.getPapel() != null ? usuario.getPapel().name() : null)
                .criancas(usuario.getCriancas() != null ? 
                         criancaMapper.paraDTOList(usuario.getCriancas()) : null)
                .criadoEm(usuario.getCriadoEm())
                .atualizadoEm(usuario.getAtualizadoEm())
                .build();
    }

    /**
     * Converte uma lista de entidades Usuario para lista de UsuarioDTO
     * 
     * @param usuarios lista de entidades Usuario
     * @return lista de UsuarioDTO correspondente
     */
    public List<UsuarioDTO> paraDTOList(List<Usuario> usuarios) {
        if (usuarios == null) {
            return null;
        }

        return usuarios.stream()
                .map(this::paraDTO)
                .collect(Collectors.toList());
    }

    /**
     * Converte um UsuarioDTO para entidade Usuario
     * 
     * @param usuarioDTO DTO do usuário
     * @return entidade Usuario correspondente
     */
    public Usuario paraEntidade(UsuarioDTO usuarioDTO) {
        if (usuarioDTO == null) {
            return null;
        }

        return Usuario.builder()
                .id(usuarioDTO.getId())
                .email(usuarioDTO.getEmail())
                .nome(usuarioDTO.getNome())
                .papel(stringParaPapel(usuarioDTO.getPapel()))
                .build();
    }

    /**
     * Atualiza uma entidade Usuario existente com dados do DTO
     * 
     * @param usuarioDTO DTO com os novos dados
     * @param usuario entidade Usuario a ser atualizada
     */
    public void atualizarEntidade(UsuarioDTO usuarioDTO, Usuario usuario) {
        if (usuarioDTO == null || usuario == null) {
            return;
        }

        if (usuarioDTO.getEmail() != null) {
            usuario.setEmail(usuarioDTO.getEmail());
        }
        if (usuarioDTO.getNome() != null) {
            usuario.setNome(usuarioDTO.getNome());
        }
        if (usuarioDTO.getPapel() != null) {
            usuario.setPapel(stringParaPapel(usuarioDTO.getPapel()));
        }
    }

    /**
     * Converte uma entidade Usuario para UsuarioDTO resumido (sem crianças)
     * 
     * @param usuario entidade Usuario
     * @return UsuarioDTO resumido
     */
    public UsuarioDTO paraDTOResumido(Usuario usuario) {
        if (usuario == null) {
            return null;
        }

        return UsuarioDTO.builder()
                .id(usuario.getId())
                .email(usuario.getEmail())
                .nome(usuario.getNome())
                .papel(usuario.getPapel() != null ? usuario.getPapel().name() : null)
                .criadoEm(usuario.getCriadoEm())
                .atualizadoEm(usuario.getAtualizadoEm())
                .build();
    }

    /**
     * Converte String para enum PapelUsuario
     * 
     * @param papel string do papel
     * @return enum PapelUsuario correspondente
     */
    private Usuario.PapelUsuario stringParaPapel(String papel) {
        if (papel == null) {
            return Usuario.PapelUsuario.RESPONSAVEL;
        }
        try {
            return Usuario.PapelUsuario.valueOf(papel);
        } catch (IllegalArgumentException e) {
            return Usuario.PapelUsuario.RESPONSAVEL;
        }
    }
}
