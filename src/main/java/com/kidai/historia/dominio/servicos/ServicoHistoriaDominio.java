package com.kidai.historia.dominio.servicos;

import com.kidai.historia.dominio.entidades.Historia;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Serviço de domínio para História contendo regras de negócio específicas
 * 
 * @author Sistema KidAI
 * @version 1.0.0
 */
@Service
public class ServicoHistoriaDominio {

    /**
     * Filtra histórias baseado nos critérios de busca
     * 
     * @param historias lista de histórias para filtrar
     * @param termoBusca termo de busca (opcional)
     * @param faixaEtaria faixa etária (opcional)
     * @param tags lista de tags (opcional)
     * @return lista de histórias filtradas
     */
    public List<Historia> filtrarHistorias(List<Historia> historias, String termoBusca, 
                                         String faixaEtaria, List<String> tags) {
        return historias.stream()
                .filter(historia -> historia.estaAtiva())
                .filter(historia -> historia.correspondeAoTermoBusca(termoBusca))
                .filter(historia -> historia.correspondeAFaixaEtaria(faixaEtaria))
                .filter(historia -> possuiAlgumaTag(historia, tags))
                .collect(Collectors.toList());
    }

    /**
     * Ordena histórias por título em ordem alfabética
     * 
     * @param historias lista de histórias para ordenar
     * @return lista de histórias ordenadas por título
     */
    public List<Historia> ordenarPorTitulo(List<Historia> historias) {
        return historias.stream()
                .sorted((h1, h2) -> h1.getTitulo().compareToIgnoreCase(h2.getTitulo()))
                .collect(Collectors.toList());
    }

    /**
     * Ordena histórias por autor em ordem alfabética
     * 
     * @param historias lista de histórias para ordenar
     * @return lista de histórias ordenadas por autor
     */
    public List<Historia> ordenarPorAutor(List<Historia> historias) {
        return historias.stream()
                .sorted((h1, h2) -> h1.getAutor().compareToIgnoreCase(h2.getAutor()))
                .collect(Collectors.toList());
    }

    /**
     * Ordena histórias por data de criação (mais recentes primeiro)
     * 
     * @param historias lista de histórias para ordenar
     * @return lista de histórias ordenadas por data de criação
     */
    public List<Historia> ordenarPorDataCriacao(List<Historia> historias) {
        return historias.stream()
                .sorted((h1, h2) -> h2.getCriadaEm().compareTo(h1.getCriadaEm()))
                .collect(Collectors.toList());
    }

    /**
     * Extrai todas as tags únicas de uma lista de histórias
     * 
     * @param historias lista de histórias
     * @return lista de tags únicas
     */
    public List<String> extrairTagsUnicas(List<Historia> historias) {
        return historias.stream()
                .filter(Historia::estaAtiva)
                .flatMap(historia -> historia.getTags().stream())
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Extrai todas as faixas etárias únicas de uma lista de histórias
     * 
     * @param historias lista de histórias
     * @return lista de faixas etárias únicas
     */
    public List<String> extrairFaixasEtariasUnicas(List<Historia> historias) {
        return historias.stream()
                .filter(Historia::estaAtiva)
                .map(Historia::getFaixaEtaria)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Busca histórias recomendadas para uma faixa etária específica
     * 
     * @param historias lista de histórias disponíveis
     * @param faixaEtaria faixa etária da criança
     * @param limite número máximo de histórias a retornar
     * @return lista de histórias recomendadas
     */
    public List<Historia> buscarHistoriasRecomendadas(List<Historia> historias, 
                                                    String faixaEtaria, int limite) {
        return historias.stream()
                .filter(Historia::estaAtiva)
                .filter(historia -> historia.getFaixaEtaria().equals(faixaEtaria))
                .sorted((h1, h2) -> h2.getCriadaEm().compareTo(h1.getCriadaEm()))
                .limit(limite)
                .collect(Collectors.toList());
    }

    /**
     * Valida se uma história está pronta para publicação
     * 
     * @param historia história para validar
     * @return true se está válida, false caso contrário
     */
    public boolean validarHistoriaParaPublicacao(Historia historia) {
        return historia != null &&
               historia.getTitulo() != null && !historia.getTitulo().trim().isEmpty() &&
               historia.getAutor() != null && !historia.getAutor().trim().isEmpty() &&
               historia.getDescricao() != null && !historia.getDescricao().trim().isEmpty() &&
               historia.getLicao() != null && !historia.getLicao().trim().isEmpty() &&
               historia.getFaixaEtaria() != null && !historia.getFaixaEtaria().trim().isEmpty() &&
               historia.getImagemCapa() != null && !historia.getImagemCapa().trim().isEmpty() &&
               historia.getPaginas() != null && !historia.getPaginas().isEmpty() &&
               historia.getTags() != null && !historia.getTags().isEmpty();
    }

    /**
     * Gera um slug baseado no título da história
     * 
     * @param titulo título da história
     * @return slug gerado
     */
    public String gerarSlug(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            return "";
        }
        
        return titulo.toLowerCase()
                .trim()
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("\\s+", "-")
                .replaceAll("-+", "-")
                .replaceAll("^-|-$", "");
    }

    /**
     * Verifica se a história possui alguma das tags especificadas
     * 
     * @param historia história para verificar
     * @param tags lista de tags para verificar
     * @return true se possui alguma tag, false caso contrário
     */
    private boolean possuiAlgumaTag(Historia historia, List<String> tags) {
        if (tags == null || tags.isEmpty()) {
            return true;
        }
        
        return tags.stream().anyMatch(historia::possuiTag);
    }
}
