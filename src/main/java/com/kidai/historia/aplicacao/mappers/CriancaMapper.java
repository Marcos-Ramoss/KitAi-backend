package com.kidai.historia.aplicacao.mappers;

import com.kidai.historia.aplicacao.dto.CriancaDTO;
import com.kidai.historia.dominio.entidades.Crianca;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper manual para conversão entre Crianca e CriancaDTO
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Component
public class CriancaMapper {

    /**
     * Converte uma entidade Crianca para CriancaDTO
     * 
     * @param crianca entidade Crianca
     * @return CriancaDTO correspondente
     */
    public CriancaDTO paraDTO(Crianca crianca) {
        if (crianca == null) {
            return null;
        }

        return CriancaDTO.builder()
                .id(crianca.getId())
                .nome(crianca.getNome())
                .dataNascimento(crianca.getDataNascimento())
                .usuarioId(crianca.getUsuario() != null ? crianca.getUsuario().getId() : null)
                .nomeResponsavel(crianca.getUsuario() != null ? crianca.getUsuario().getNome() : null)
                .criadaEm(crianca.getCriadaEm())
                .atualizadaEm(crianca.getAtualizadaEm())
                .build();
    }

    /**
     * Converte uma lista de entidades Crianca para lista de CriancaDTO
     * 
     * @param criancas lista de entidades Crianca
     * @return lista de CriancaDTO correspondente
     */
    public List<CriancaDTO> paraDTOList(List<Crianca> criancas) {
        if (criancas == null) {
            return null;
        }

        return criancas.stream()
                .map(this::paraDTO)
                .collect(Collectors.toList());
    }

    /**
     * Converte um CriancaDTO para entidade Crianca
     * 
     * @param criancaDTO DTO da criança
     * @return entidade Crianca correspondente
     */
    public Crianca paraEntidade(CriancaDTO criancaDTO) {
        if (criancaDTO == null) {
            return null;
        }

        return Crianca.builder()
                .id(criancaDTO.getId())
                .nome(criancaDTO.getNome())
                .dataNascimento(criancaDTO.getDataNascimento())
                .build();
    }

    /**
     * Atualiza uma entidade Crianca existente com dados do DTO
     * 
     * @param criancaDTO DTO com os novos dados
     * @param crianca entidade Crianca a ser atualizada
     */
    public void atualizarEntidade(CriancaDTO criancaDTO, Crianca crianca) {
        if (criancaDTO == null || crianca == null) {
            return;
        }

        if (criancaDTO.getNome() != null) {
            crianca.setNome(criancaDTO.getNome());
        }
        if (criancaDTO.getDataNascimento() != null) {
            crianca.setDataNascimento(criancaDTO.getDataNascimento());
        }
    }

    /**
     * Converte uma entidade Crianca para CriancaDTO resumido (sem dados do responsável)
     * 
     * @param crianca entidade Crianca
     * @return CriancaDTO resumido
     */
    public CriancaDTO paraDTOResumido(Crianca crianca) {
        if (crianca == null) {
            return null;
        }

        return CriancaDTO.builder()
                .id(crianca.getId())
                .nome(crianca.getNome())
                .dataNascimento(crianca.getDataNascimento())
                .usuarioId(crianca.getUsuario() != null ? crianca.getUsuario().getId() : null)
                .criadaEm(crianca.getCriadaEm())
                .atualizadaEm(crianca.getAtualizadaEm())
                .build();
    }

    /**
     * Converte uma lista de entidades Crianca para lista de CriancaDTO resumidos
     * 
     * @param criancas lista de entidades Crianca
     * @return lista de CriancaDTO resumidos
     */
    public List<CriancaDTO> paraDTOResumidoList(List<Crianca> criancas) {
        if (criancas == null) {
            return null;
        }

        return criancas.stream()
                .map(this::paraDTOResumido)
                .collect(Collectors.toList());
    }
}
