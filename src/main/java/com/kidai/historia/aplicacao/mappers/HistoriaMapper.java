package com.kidai.historia.aplicacao.mappers;

import com.kidai.historia.aplicacao.dto.HistoriaDTO;
import com.kidai.historia.dominio.entidades.Historia;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper manual para conversão entre História e HistoriaDTO
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Component
public class HistoriaMapper {

    /**
     * Converte uma entidade História para HistoriaDTO
     * 
     * @param historia entidade História
     * @return HistoriaDTO correspondente
     */
    public HistoriaDTO paraDTO(Historia historia) {
        if (historia == null) {
            return null;
        }

        return HistoriaDTO.builder()
                .id(historia.getId())
                .slug(historia.getSlug())
                .titulo(historia.getTitulo())
                .autor(historia.getAutor())
                .imagemCapa(historia.getImagemCapa())
                .licao(historia.getLicao())
                .faixaEtaria(historia.getFaixaEtaria())
                .descricao(historia.getDescricao())
                .paginas(historia.getPaginas())
                .tags(historia.getTags())
                .ativa(historia.getAtiva())
                .criadaEm(historia.getCriadaEm())
                .atualizadaEm(historia.getAtualizadaEm())
                .build();
    }

    /**
     * Converte uma lista de entidades História para lista de HistoriaDTO
     * 
     * @param historias lista de entidades História
     * @return lista de HistoriaDTO correspondente
     */
    public List<HistoriaDTO> paraDTOList(List<Historia> historias) {
        if (historias == null) {
            return null;
        }

        return historias.stream()
                .map(this::paraDTO)
                .collect(Collectors.toList());
    }

    /**
     * Converte um HistoriaDTO para entidade História
     * 
     * @param historiaDTO DTO da história
     * @return entidade História correspondente
     */
    public Historia paraEntidade(HistoriaDTO historiaDTO) {
        if (historiaDTO == null) {
            return null;
        }

        return Historia.builder()
                .id(historiaDTO.getId())
                .slug(historiaDTO.getSlug())
                .titulo(historiaDTO.getTitulo())
                .autor(historiaDTO.getAutor())
                .imagemCapa(historiaDTO.getImagemCapa())
                .licao(historiaDTO.getLicao())
                .faixaEtaria(historiaDTO.getFaixaEtaria())
                .descricao(historiaDTO.getDescricao())
                .paginas(historiaDTO.getPaginas())
                .tags(historiaDTO.getTags())
                .ativa(historiaDTO.getAtiva())
                .build();
    }

    /**
     * Atualiza uma entidade História existente com dados do DTO
     * 
     * @param historiaDTO DTO com os novos dados
     * @param historia entidade História a ser atualizada
     */
    public void atualizarEntidade(HistoriaDTO historiaDTO, Historia historia) {
        if (historiaDTO == null || historia == null) {
            return;
        }

        if (historiaDTO.getSlug() != null) {
            historia.setSlug(historiaDTO.getSlug());
        }
        if (historiaDTO.getTitulo() != null) {
            historia.setTitulo(historiaDTO.getTitulo());
        }
        if (historiaDTO.getAutor() != null) {
            historia.setAutor(historiaDTO.getAutor());
        }
        if (historiaDTO.getImagemCapa() != null) {
            historia.setImagemCapa(historiaDTO.getImagemCapa());
        }
        if (historiaDTO.getLicao() != null) {
            historia.setLicao(historiaDTO.getLicao());
        }
        if (historiaDTO.getFaixaEtaria() != null) {
            historia.setFaixaEtaria(historiaDTO.getFaixaEtaria());
        }
        if (historiaDTO.getDescricao() != null) {
            historia.setDescricao(historiaDTO.getDescricao());
        }
        if (historiaDTO.getPaginas() != null) {
            historia.setPaginas(historiaDTO.getPaginas());
        }
        if (historiaDTO.getTags() != null) {
            historia.setTags(historiaDTO.getTags());
        }
        if (historiaDTO.getAtiva() != null) {
            historia.setAtiva(historiaDTO.getAtiva());
        }
    }

    /**
     * Converte uma entidade História para HistoriaDTO resumido (sem páginas)
     * 
     * @param historia entidade História
     * @return HistoriaDTO resumido
     */
    public HistoriaDTO paraDTOResumido(Historia historia) {
        if (historia == null) {
            return null;
        }

        return HistoriaDTO.builder()
                .id(historia.getId())
                .slug(historia.getSlug())
                .titulo(historia.getTitulo())
                .autor(historia.getAutor())
                .imagemCapa(historia.getImagemCapa())
                .licao(historia.getLicao())
                .faixaEtaria(historia.getFaixaEtaria())
                .descricao(historia.getDescricao())
                .tags(historia.getTags())
                .ativa(historia.getAtiva())
                .criadaEm(historia.getCriadaEm())
                .atualizadaEm(historia.getAtualizadaEm())
                .build();
    }

    /**
     * Converte uma lista de entidades História para lista de HistoriaDTO resumidos
     * 
     * @param historias lista de entidades História
     * @return lista de HistoriaDTO resumidos
     */
    public List<HistoriaDTO> paraDTOResumidoList(List<Historia> historias) {
        if (historias == null) {
            return null;
        }

        return historias.stream()
                .map(this::paraDTOResumido)
                .collect(Collectors.toList());
    }
}
